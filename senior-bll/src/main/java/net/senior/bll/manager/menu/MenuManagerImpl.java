package net.senior.bll.manager.menu;

import net.senior.bll.exception.ResourceNotFoundException;
import net.senior.bll.exception.ValidationException;
import net.senior.bll.transformer.ProductTransformer;
import net.senior.common.bean.ProductBean;
import net.senior.common.constant.SeniorConstant;
import net.senior.dal.annotation.Category;
import net.senior.dal.annotation.Product;
import net.senior.dal.repository.CategoryRepository;
import net.senior.dal.repository.ProductRepository;
import net.senior.dal.util.HibernateConnectionManager;

import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class MenuManagerImpl implements MenuManager {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductTransformer productTransformer;

    public MenuManagerImpl() {
        this(
                new ProductRepository(),
                new CategoryRepository(),
                new ProductTransformer()
        );
    }

    public MenuManagerImpl(
            ProductRepository productRepository,
            CategoryRepository categoryRepository,
            ProductTransformer productTransformer
    ) {
        this.productRepository = Objects.requireNonNull(
                productRepository,
                "ProductRepository cannot be null"
        );

        this.categoryRepository = Objects.requireNonNull(
                categoryRepository,
                "CategoryRepository cannot be null"
        );

        this.productTransformer = Objects.requireNonNull(
                productTransformer,
                "ProductTransformer cannot be null"
        );
    }

    // ==========================================
    // Product Management
    // ==========================================

    @Override
    public ProductBean addProduct(
            ProductBean productBean,
            Integer providerId,
            String lang
    ) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProductData(productBean, providerId, lang);

            Category category = findOwnedCategory(
                    productBean.getCategoryId(),
                    providerId
            );

            ProductBean normalizedBean = normalizeProductBean(productBean);

            // New products are inactive by default.
            normalizedBean.setActive(Boolean.FALSE);

            Product product = productTransformer
                    .transformFromBeanToEntity(normalizedBean);

            product.setCategory(category);

            Product savedProduct = productRepository.add(product);

            return productTransformer.transformFromEntityToBean(
                    savedProduct,
                    lang
            );
        });
    }

    @Override
    public ProductBean updateProduct(
            ProductBean productBean,
            Integer providerId,
            String lang
    ) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProductData(productBean, providerId, lang);

            if (productBean.getId() == null || productBean.getId() <= 0) {
                throw new ValidationException(
                        "Product ID is required"
                );
            }

            // Verify that the product belongs to this provider.
            Product existingProduct = productRepository.findByIdAndProviderId(
                    productBean.getId(),
                    providerId
            );

            if (existingProduct == null) {
                throw new ResourceNotFoundException(
                        "Product not found for the current provider"
                );
            }

            // Verify ownership of the new category.
            Category category = findOwnedCategory(
                    productBean.getCategoryId(),
                    providerId
            );

            // Update product fields.
            existingProduct.setNameAr(productBean.getNameAr().trim());
            existingProduct.setNameEn(productBean.getNameEn().trim());

            existingProduct.setDescriptionAr(
                    productBean.getDescriptionAr().trim()
            );

            existingProduct.setDescriptionEn(
                    productBean.getDescriptionEn().trim()
            );

            existingProduct.setPrice(productBean.getPrice());

            existingProduct.setImagePath(
                    productBean.getImagePath().trim()
            );

            existingProduct.setCategory(category);

            // Preserve the existing active status.
            Product updatedProduct = productRepository.update(
                    existingProduct
            );

            return productTransformer.transformFromEntityToBean(
                    updatedProduct,
                    lang
            );
        });
    }

    @Override
    public ProductBean activateProduct(
            Integer productId,
            Integer providerId,
            String lang
    ) {
        return changeProductStatus(
                productId,
                providerId,
                lang,
                Boolean.TRUE
        );
    }

    @Override
    public ProductBean deactivateProduct(
            Integer productId,
            Integer providerId,
            String lang
    ) {
        return changeProductStatus(
                productId,
                providerId,
                lang,
                Boolean.FALSE
        );
    }

    // ==========================================
    // Product Retrieval
    // ==========================================

    @Override
    public ProductBean findProductById(
            Integer productId,
            Integer providerId,
            String lang
    ) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);
            validateLanguage(lang);
            validateProductId(productId);

            Product product = productRepository.findByIdAndProviderId(
                    productId,
                    providerId
            );

            if (product == null) {
                throw new ResourceNotFoundException(
                        "Product not found for the current provider"
                );
            }

            return productTransformer.transformFromEntityToBean(
                    product,
                    lang
            );
        });
    }

    @Override
    public List<ProductBean> findAllProducts(
            Integer providerId,
            String lang
    ) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);
            validateLanguage(lang);

            List<Product> products = productRepository.findByProviderId(
                    providerId
            );

            return transformProducts(products, lang);
        });
    }

    @Override
    public List<ProductBean> findAllActiveProducts(
            Integer providerId,
            String lang
    ) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);
            validateLanguage(lang);

            List<Product> products = productRepository.findByProviderId(
                    providerId
            );

            List<Product> activeProducts = products.stream()
                    .filter(product -> Boolean.TRUE.equals(product.getActive()))
                    .toList();

            return transformProducts(activeProducts, lang);
        });
    }

    @Override
    public List<ProductBean> findProductsByCategory(
            Integer categoryId,
            Integer providerId,
            String lang
    ) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);
            validateLanguage(lang);
            validateCategoryId(categoryId);

            // Verify that the category belongs to this provider.
            findOwnedCategory(categoryId, providerId);

            List<Product> products = productRepository.findByProviderId(
                    providerId
            );

            List<Product> filteredProducts = products.stream()
                    .filter(product ->
                            product.getCategory() != null
                                    && categoryId.equals(
                                    product.getCategory().getId()
                            )
                    )
                    .toList();

            return transformProducts(filteredProducts, lang);
        });
    }

    @Override
    public List<ProductBean> findProductsByCategoryAndStatus(
            Integer categoryId,
            Boolean active,
            Integer providerId,
            String lang
    ) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);
            validateLanguage(lang);
            validateCategoryId(categoryId);

            if (active == null) {
                throw new ValidationException(
                        "Product status is required"
                );
            }

            findOwnedCategory(categoryId, providerId);

            List<Product> products = productRepository.findByProviderId(
                    providerId
            );

            List<Product> filteredProducts = products.stream()
                    .filter(product ->
                            product.getCategory() != null
                                    && categoryId.equals(
                                    product.getCategory().getId()
                            )
                                    && active.equals(product.getActive())
                    )
                    .toList();

            return transformProducts(filteredProducts, lang);
        });
    }

    // ==========================================
    // Product Search
    // ==========================================

    @Override
    public List<ProductBean> findProductsByName(
            String keyword,
            Integer providerId,
            String lang
    ) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);
            validateLanguage(lang);
            validateKeyword(keyword);

            String normalizedKeyword = keyword.trim()
                    .toLowerCase(Locale.ROOT);

            List<Product> products = productRepository.findByProviderId(
                    providerId
            );

            List<Product> filteredProducts = products.stream()
                    .filter(product -> {
                        String name = SeniorConstant.LANG_AR.equals(lang)
                                ? product.getNameAr()
                                : product.getNameEn();

                        return name != null
                                && name.toLowerCase(Locale.ROOT)
                                .contains(normalizedKeyword);
                    })
                    .toList();

            return transformProducts(filteredProducts, lang);
        });
    }

    @Override
    public List<ProductBean> findProductsByDescription(
            String keyword,
            Integer providerId,
            String lang
    ) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);
            validateLanguage(lang);
            validateKeyword(keyword);

            String normalizedKeyword = keyword.trim()
                    .toLowerCase(Locale.ROOT);

            List<Product> products = productRepository.findByProviderId(
                    providerId
            );

            List<Product> filteredProducts = products.stream()
                    .filter(product -> {
                        String description =
                                SeniorConstant.LANG_AR.equals(lang)
                                        ? product.getDescriptionAr()
                                        : product.getDescriptionEn();

                        return description != null
                                && description.toLowerCase(Locale.ROOT)
                                .contains(normalizedKeyword);
                    })
                    .toList();

            return transformProducts(filteredProducts, lang);
        });
    }

    // ==========================================
    // Product Filtering
    // ==========================================

    @Override
    public List<ProductBean> findProductsByPriceRange(
            Float minPrice,
            Float maxPrice,
            Integer providerId,
            String lang
    ) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);
            validateLanguage(lang);

            if (minPrice == null || maxPrice == null
                    || !Float.isFinite(minPrice)
                    || !Float.isFinite(maxPrice)
                    || minPrice < 0
                    || maxPrice < minPrice) {
                throw new ValidationException(
                        "Invalid product price range"
                );
            }

            List<Product> products = productRepository.findByProviderId(
                    providerId
            );

            List<Product> filteredProducts = products.stream()
                    .filter(product ->
                            product.getPrice() != null
                                    && product.getPrice() >= minPrice
                                    && product.getPrice() <= maxPrice
                    )
                    .toList();

            return transformProducts(filteredProducts, lang);
        });
    }

    // ==========================================
    // Product Statistics
    // ==========================================

    @Override
    public Long countProducts(Integer providerId) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);

            return (long) productRepository.findByProviderId(providerId).size();
        });
    }

    @Override
    public Long countProductsByCategory(
            Integer categoryId,
            Integer providerId
    ) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);
            validateCategoryId(categoryId);

            findOwnedCategory(categoryId, providerId);

            return productRepository.findByProviderId(providerId)
                    .stream()
                    .filter(product ->
                            product.getCategory() != null
                                    && categoryId.equals(
                                    product.getCategory().getId()
                            )
                    )
                    .count();
        });
    }

    @Override
    public Long countProductsByStatus(
            Boolean active,
            Integer providerId
    ) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);

            if (active == null) {
                throw new ValidationException(
                        "Product status is required"
                );
            }

            return productRepository.findByProviderId(providerId)
                    .stream()
                    .filter(product -> active.equals(product.getActive()))
                    .count();
        });
    }

    // ==========================================
    // Private Helper Methods
    // ==========================================

    private Category findOwnedCategory(
            Integer categoryId,
            Integer providerId
    ) {
        Category category = categoryRepository.findByIdAndProviderId(
                categoryId,
                providerId
        );

        if (category == null) {
            throw new ResourceNotFoundException(
                    "Category not found for the current provider"
            );
        }

        return category;
    }

    private ProductBean changeProductStatus(
            Integer productId,
            Integer providerId,
            String lang,
            Boolean active
    ) {
        return HibernateConnectionManager.executeInTransaction(session -> {

            validateProviderId(providerId);
            validateProductId(productId);
            validateLanguage(lang);

            Product product = productRepository.findByIdAndProviderId(
                    productId,
                    providerId
            );

            if (product == null) {
                throw new ResourceNotFoundException(
                        "Product not found for the current provider"
                );
            }

            product.setActive(active);

            Product updatedProduct = productRepository.update(product);

            return productTransformer.transformFromEntityToBean(
                    updatedProduct,
                    lang
            );
        });
    }

    private ProductBean normalizeProductBean(ProductBean productBean) {

        ProductBean normalizedBean = new ProductBean();

        normalizedBean.setNameAr(productBean.getNameAr().trim());
        normalizedBean.setNameEn(productBean.getNameEn().trim());

        normalizedBean.setDescriptionAr(
                productBean.getDescriptionAr().trim()
        );

        normalizedBean.setDescriptionEn(
                productBean.getDescriptionEn().trim()
        );

        normalizedBean.setPrice(productBean.getPrice());

        normalizedBean.setImagePath(
                productBean.getImagePath().trim()
        );

        return normalizedBean;
    }

    private List<ProductBean> transformProducts(
            List<Product> products,
            String lang
    ) {
        return products.stream()
                .map(product ->
                        productTransformer.transformFromEntityToBean(
                                product,
                                lang
                        )
                )
                .toList();
    }

    // ==========================================
    // Validation Methods
    // ==========================================

    private void validateProductData(
            ProductBean productBean,
            Integer providerId,
            String lang
    ) {
        if (productBean == null) {
            throw new ValidationException(
                    "Product data cannot be null"
            );
        }

        validateProviderId(providerId);
        validateLanguage(lang);

        validateCategoryId(productBean.getCategoryId());

        if (productBean.getNameAr() == null
                || productBean.getNameAr().isBlank()) {
            throw new ValidationException(
                    "Arabic product name is required"
            );
        }

        if (productBean.getNameEn() == null
                || productBean.getNameEn().isBlank()) {
            throw new ValidationException(
                    "English product name is required"
            );
        }

        if (productBean.getNameAr().trim().length() > 45
                || productBean.getNameEn().trim().length() > 45) {
            throw new ValidationException(
                    "Product name cannot exceed 45 characters"
            );
        }

        if (productBean.getDescriptionAr() == null
                || productBean.getDescriptionAr().isBlank()) {
            throw new ValidationException(
                    "Arabic product description is required"
            );
        }

        if (productBean.getDescriptionEn() == null
                || productBean.getDescriptionEn().isBlank()) {
            throw new ValidationException(
                    "English product description is required"
            );
        }

        if (productBean.getPrice() == null
                || !Float.isFinite(productBean.getPrice())
                || productBean.getPrice() < 0) {
            throw new ValidationException(
                    "Product price must be a valid non-negative number"
            );
        }

        if (productBean.getImagePath() == null
                || productBean.getImagePath().isBlank()) {
            throw new ValidationException(
                    "Product image path is required"
            );
        }

        if (productBean.getImagePath().trim().length() > 255) {
            throw new ValidationException(
                    "Product image path cannot exceed 255 characters"
            );
        }
    }

    private void validateProviderId(Integer providerId) {
        if (providerId == null || providerId <= 0) {
            throw new ValidationException(
                    "Invalid provider ID"
            );
        }
    }

    private void validateProductId(Integer productId) {
        if (productId == null || productId <= 0) {
            throw new ValidationException(
                    "Invalid product ID"
            );
        }
    }

    private void validateCategoryId(Integer categoryId) {
        if (categoryId == null || categoryId <= 0) {
            throw new ValidationException(
                    "Invalid category ID"
            );
        }
    }

    private void validateLanguage(String lang) {
        if (!SeniorConstant.LANG_AR.equals(lang)
                && !SeniorConstant.LANG_EN.equals(lang)) {
            throw new ValidationException(
                    "Unsupported language"
            );
        }
    }

    private void validateKeyword(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            throw new ValidationException(
                    "Search keyword cannot be empty"
            );
        }
    }
}
