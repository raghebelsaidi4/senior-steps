package net.senior.spring.dal.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import net.senior.spring.dal.entity.Category;
import net.senior.spring.dal.entity.Product;
import org.hibernate.Session;

import java.util.List;

import static net.senior.dal.util.HibernateConnectionManager.getCurrentSession;

public class ProductRepository extends AbstractEntityRepository<Product> {

    public ProductRepository() {
        super(Product.class);
    }

    // Find product by Arabic name
    public List<Product> findByNameAr(String nameAr) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(builder.equal(root.get("nameAr"), nameAr));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find product by English name
    public List<Product> findByNameEn(String nameEn) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(builder.equal(root.get("nameEn"), nameEn));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Search products by Arabic name
    public List<Product> searchByNameAr(String keyword) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("nameAr")),
                                "%" + keyword.toLowerCase() + "%"
                        )
                );

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Search products by English name
    public List<Product> searchByNameEn(String keyword) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("nameEn")),
                                "%" + keyword.toLowerCase() + "%"
                        )
                );

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Search products by Arabic description
    public List<Product> searchByDescriptionAr(String keyword) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("descriptionAr")),
                                "%" + keyword.toLowerCase() + "%"
                        )
                );

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Search products by English description
    public List<Product> searchByDescriptionEn(String keyword) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("descriptionEn")),
                                "%" + keyword.toLowerCase() + "%"
                        )
                );

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find products by category
    public List<Product> findByCategory(Category category) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(builder.equal(root.get("category"), category));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find products by category ID
    public List<Product> findByCategoryId(Integer categoryId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(builder.equal(root.get("category").get("id"), categoryId));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find products by category ID and active status
    public List<Product> findByCategoryIdAndActive(
            Integer categoryId,
            Boolean active
    ) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(
                        builder.equal(root.get("category").get("id"), categoryId),
                        builder.equal(root.get("active"), active)
                );

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find products by active status
    public List<Product> findByActive(Boolean active) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(builder.equal(root.get("active"), active));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find all active products
    public List<Product> findAllActive() {
        return findByActive(true);
    }

    // Find products with price less than or equal to a value
    public List<Product> findByMaxPrice(Float maxPrice) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(builder.le(root.get("price"), maxPrice));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find products with price greater than or equal to a value
    public List<Product> findByMinPrice(Float minPrice) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(builder.ge(root.get("price"), minPrice));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find products within a price range
    public List<Product> findByPriceBetween(Float minPrice, Float maxPrice) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(builder.between(root.get("price"), minPrice, maxPrice));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find products that have appeared in orders
    public List<Product> findProductsWithOrderItems() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(builder.isNotEmpty(root.get("orderItems")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find products that have never appeared in orders
    public List<Product> findProductsWithoutOrderItems() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .where(builder.isEmpty(root.get("orderItems")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find all products ordered by English name
    public List<Product> findAllOrderByNameEn() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .orderBy(builder.asc(root.get("nameEn")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find all products ordered by price ascending
    public List<Product> findAllOrderByPriceAsc() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .orderBy(builder.asc(root.get("price")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find all products ordered by price descending
    public List<Product> findAllOrderByPriceDesc() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Product> query = builder.createQuery(Product.class);

        Root<Product> root = query.from(Product.class);

        query.select(root)
                .orderBy(builder.desc(root.get("price")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Count all products
    public Long count() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<Product> root = query.from(Product.class);

        query.select(builder.count(root));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count products by category ID
    public Long countByCategoryId(Integer categoryId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<Product> root = query.from(Product.class);

        query.select(builder.count(root))
                .where(builder.equal(root.get("category").get("id"), categoryId));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count products by active status
    public Long countByActive(Boolean active) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<Product> root = query.from(Product.class);

        query.select(builder.count(root))
                .where(builder.equal(root.get("active"), active));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    public Product findByIdAndProviderId(
            Integer productId,
            Integer providerId
    ) {
        Session session = getCurrentSession();

        return session.createQuery("""
                        SELECT p
                        FROM Product p
                        WHERE p.id = :productId
                          AND p.category.provider.id = :providerId
                        """, Product.class)
                .setParameter("productId", productId)
                .setParameter("providerId", providerId)
                .uniqueResult();
    }

    public List<Product> findByProviderId(Integer providerId) {
        Session session = getCurrentSession();

        return session.createQuery("""
                        SELECT p
                        FROM Product p
                        WHERE p.category.provider.id = :providerId
                        """, Product.class)
                .setParameter("providerId", providerId)
                .getResultList();
    }

    public List<Product> findByProviderIdAndActive(
            Integer providerId,
            Boolean active
    ) {
        Session session = getCurrentSession();

        return session.createQuery("""
                        SELECT p
                        FROM Product p
                        WHERE p.category.provider.id = :providerId
                          AND p.active = :active
                        """, Product.class)
                .setParameter("providerId", providerId)
                .setParameter("active", active)
                .getResultList();
    }
}
