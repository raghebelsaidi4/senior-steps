package net.senior.bll.manager.category;

import net.senior.bll.exception.DuplicateResourceException;
import net.senior.bll.exception.ResourceNotFoundException;
import net.senior.bll.exception.ValidationException;
import net.senior.bll.manager.category.CategoryManager;
import net.senior.common.bean.CategoryBean;
import net.senior.dal.annotation.Category;
import net.senior.dal.annotation.Provider;
import net.senior.dal.repository.CategoryRepository;
import net.senior.dal.repository.ProviderRepository;
import net.senior.dal.util.HibernateConnectionManager;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import static net.senior.common.constant.SeniorConstant.LANG_AR;
import static net.senior.common.constant.SeniorConstant.LANG_EN;

public class CategoryManagerImpl implements CategoryManager {

    private final CategoryRepository categoryRepository;
    private final ProviderRepository providerRepository;

    public CategoryManagerImpl(
            CategoryRepository categoryRepository,
            ProviderRepository providerRepository
    ) {
        this.categoryRepository = categoryRepository;
        this.providerRepository = providerRepository;
    }

    // =========================
    // Create
    // =========================

    @Override
    public CategoryBean addCategory(
            CategoryBean categoryBean,
            Integer providerId,
            String lang
    ) {

        validateLanguage(lang);
        validateId(providerId);
        validateCategoryBean(categoryBean);

        return HibernateConnectionManager.executeInTransaction(session -> {

            Provider provider = getProviderOrThrow(providerId);

            String nameAr = normalize(categoryBean.getNameAr());
            String nameEn = normalize(categoryBean.getNameEn());

            validateUniqueNames(
                    nameAr,
                    nameEn,
                    providerId,
                    null
            );

            Category category = transformBeanToEntity(categoryBean);

            // The category must belong to the specified provider.
            category.setProvider(provider);

            categoryRepository.add(category);

            return transformEntityToBean(category, lang);
        });
    }

    // =========================
    // Update
    // =========================

    @Override
    public CategoryBean updateCategory(
            CategoryBean categoryBean,
            Integer providerId,
            String lang
    ) {

        validateLanguage(lang);
        validateId(providerId);
        validateCategoryBean(categoryBean);

        if (categoryBean.getId() == null) {
            throw new ValidationException("Category ID is required.");
        }

        validateId(categoryBean.getId());

        return HibernateConnectionManager.executeInTransaction(session -> {

            Category existingCategory = getCategoryOrThrow(
                    categoryBean.getId(),
                    providerId
            );

            String nameAr = normalize(categoryBean.getNameAr());
            String nameEn = normalize(categoryBean.getNameEn());

            validateUniqueNames(
                    nameAr,
                    nameEn,
                    providerId,
                    existingCategory.getId()
            );

            existingCategory.setNameAr(nameAr);
            existingCategory.setNameEn(nameEn);
            existingCategory.setDescriptionAr(
                    normalize(categoryBean.getDescriptionAr())
            );
            existingCategory.setDescriptionEn(
                    normalize(categoryBean.getDescriptionEn())
            );

            Category updatedCategory =
                    categoryRepository.update(existingCategory);

            return transformEntityToBean(updatedCategory, lang);
        });
    }

    // =========================
    // Delete
    // =========================

    @Override
    public void deleteCategory(Integer categoryId, Integer providerId) {

        validateId(categoryId);
        validateId(providerId);

        HibernateConnectionManager.executeInTransaction(session -> {

            Category category = getCategoryOrThrow(
                    categoryId,
                    providerId
            );

            if (!category.getProducts().isEmpty()) {
                throw new ValidationException(
                        "Cannot delete category because it contains products."
                );
            }

            categoryRepository.delete(categoryId);

            return null;
        });
    }

    // =========================
    // Find
    // =========================

    @Override
    public CategoryBean findCategoryById(
            Integer categoryId,
            Integer providerId,
            String lang
    ) {

        validateLanguage(lang);
        validateId(categoryId);
        validateId(providerId);

        return HibernateConnectionManager.executeInTransaction(session -> {

            Category category = getCategoryOrThrow(
                    categoryId,
                    providerId
            );

            return transformEntityToBean(category, lang);
        });
    }

    // =========================
    // Retrieve
    // =========================

    @Override
    public List<CategoryBean> findAllCategories(
            Integer providerId,
            String lang
    ) {

        validateLanguage(lang);
        validateId(providerId);

        return HibernateConnectionManager.executeInTransaction(session -> {

            // This query returns only categories belonging to this provider.
            List<Category> categories =
                    categoryRepository.findByProviderId(providerId);

            sortCategories(categories, lang);

            return transformList(categories, lang);
        });
    }

    // =========================
    // Search
    // =========================

    @Override
    public List<CategoryBean> searchCategories(
            String keyword,
            Integer providerId,
            String lang
    ) {

        validateLanguage(lang);
        validateId(providerId);

        keyword = normalize(keyword);

        if (keyword == null) {
            throw new ValidationException("Search keyword is required.");
        }

        final String searchKeyword =
                keyword.toLowerCase(Locale.ROOT);

        return HibernateConnectionManager.executeInTransaction(session -> {

            /*
             * Fetch only this provider's categories.
             * This prevents searching or exposing another provider's data.
             */
            List<Category> categories =
                    categoryRepository.findByProviderId(providerId);

            List<Category> matchedCategories = new ArrayList<>();

            for (Category category : categories) {

                boolean matchesNameAr =
                        containsIgnoreCase(
                                category.getNameAr(),
                                searchKeyword
                        );

                boolean matchesNameEn =
                        containsIgnoreCase(
                                category.getNameEn(),
                                searchKeyword
                        );

                boolean matchesDescriptionAr =
                        containsIgnoreCase(
                                category.getDescriptionAr(),
                                searchKeyword
                        );

                boolean matchesDescriptionEn =
                        containsIgnoreCase(
                                category.getDescriptionEn(),
                                searchKeyword
                        );

                if (matchesNameAr
                        || matchesNameEn
                        || matchesDescriptionAr
                        || matchesDescriptionEn) {

                    matchedCategories.add(category);
                }
            }

            sortCategories(matchedCategories, lang);

            return transformList(matchedCategories, lang);
        });
    }

    // =========================
    // Count
    // =========================

    @Override
    public Long countCategories(Integer providerId) {

        validateId(providerId);

        return HibernateConnectionManager.executeInTransaction(session -> {

            // Count only categories belonging to this provider.
            return categoryRepository.countByProviderId(providerId);
        });
    }

    // =========================
    // Helper Methods
    // =========================

    private Provider getProviderOrThrow(Integer providerId) {

        Provider provider = providerRepository.findById(providerId);

        if (provider == null) {
            throw new ResourceNotFoundException(
                    "Provider not found with ID: " + providerId
            );
        }

        return provider;
    }

    private Category getCategoryOrThrow(
            Integer categoryId,
            Integer providerId
    ) {

        /*
         * Important:
         * We do not use findById(categoryId) here.
         *
         * The query checks both category ID and provider ID.
         * A provider cannot access another provider's category.
         */
        Category category =
                categoryRepository.findByIdAndProviderId(
                        categoryId,
                        providerId
                );

        if (category == null) {
            throw new ResourceNotFoundException(
                    "Category not found for this provider."
            );
        }

        return category;
    }

    private void validateCategoryBean(CategoryBean bean) {

        if (bean == null) {
            throw new ValidationException("Category data is required.");
        }

        if (normalize(bean.getNameAr()) == null
                && normalize(bean.getNameEn()) == null) {

            throw new ValidationException(
                    "At least one category name is required."
            );
        }

        if (normalize(bean.getDescriptionAr()) == null) {
            throw new ValidationException(
                    "Arabic category description is required."
            );
        }

        if (normalize(bean.getDescriptionEn()) == null) {
            throw new ValidationException(
                    "English category description is required."
            );
        }
    }

    private void validateUniqueNames(
            String nameAr,
            String nameEn,
            Integer providerId,
            Integer excludedCategoryId
    ) {

        /*
         * The existing repository has a provider-scoped English-name
         * lookup, but no Arabic equivalent.
         *
         * Fetching this provider's categories lets us check both names
         * within the correct provider only.
         */
        List<Category> categories =
                categoryRepository.findByProviderId(providerId);

        for (Category category : categories) {

            if (excludedCategoryId != null
                    && category.getId().equals(excludedCategoryId)) {
                continue;
            }

            if (nameAr != null
                    && nameAr.equalsIgnoreCase(category.getNameAr())) {

                throw new DuplicateResourceException(
                        "Arabic category name already exists for this provider."
                );
            }

            if (nameEn != null
                    && nameEn.equalsIgnoreCase(category.getNameEn())) {

                throw new DuplicateResourceException(
                        "English category name already exists for this provider."
                );
            }
        }
    }

    private void validateLanguage(String lang) {

        if (!LANG_AR.equals(lang) && !LANG_EN.equals(lang)) {
            throw new ValidationException(
                    "Language must be either 'ar' or 'en'."
            );
        }
    }

    private void validateId(Integer id) {

        if (id == null || id <= 0) {
            throw new ValidationException("Invalid ID.");
        }
    }

    private String normalize(String value) {

        if (value == null) {
            return null;
        }

        String normalized = value.trim();

        return normalized.isEmpty() ? null : normalized;
    }

    private boolean containsIgnoreCase(String value, String keyword) {

        return value != null
                && value.toLowerCase(Locale.ROOT).contains(keyword);
    }

    private void sortCategories(
            List<Category> categories,
            String lang
    ) {

        Comparator<Category> comparator =
                LANG_AR.equals(lang)
                        ? Comparator.comparing(
                        Category::getNameAr,
                        Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
                )
                        : Comparator.comparing(
                        Category::getNameEn,
                        Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
                );

        categories.sort(comparator);
    }

    // =========================
    // Transformation
    // =========================

    private Category transformBeanToEntity(CategoryBean bean) {

        Category category = new Category();

        category.setNameAr(normalize(bean.getNameAr()));
        category.setNameEn(normalize(bean.getNameEn()));
        category.setDescriptionAr(
                normalize(bean.getDescriptionAr())
        );
        category.setDescriptionEn(
                normalize(bean.getDescriptionEn())
        );

        // Provider is assigned separately by the Manager.
        // Never trust a Provider entity or ID from the Bean.

        return category;
    }

    private CategoryBean transformEntityToBean(
            Category category,
            String lang
    ) {

        if (category == null) {
            return null;
        }

        CategoryBean bean = new CategoryBean();

        bean.setId(category.getId());
        bean.setNameAr(category.getNameAr());
        bean.setNameEn(category.getNameEn());
        bean.setDescriptionAr(category.getDescriptionAr());
        bean.setDescriptionEn(category.getDescriptionEn());

        if (category.getProvider() != null) {
            bean.setProviderId(category.getProvider().getId());
        }

        if (LANG_AR.equals(lang)) {
            bean.setName(category.getNameAr());
            bean.setDescription(category.getDescriptionAr());
        } else {
            bean.setName(category.getNameEn());
            bean.setDescription(category.getDescriptionEn());
        }

        return bean;
    }

    private List<CategoryBean> transformList(
            List<Category> categories,
            String lang
    ) {

        List<CategoryBean> result = new ArrayList<>();

        for (Category category : categories) {
            result.add(transformEntityToBean(category, lang));
        }

        return result;
    }
}