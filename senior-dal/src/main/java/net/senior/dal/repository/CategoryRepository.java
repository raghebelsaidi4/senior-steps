package net.senior.dal.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import net.senior.dal.annotation.Category;
import net.senior.dal.annotation.Provider;
import org.hibernate.Session;

import java.util.List;

import static net.senior.dal.util.HibernateConnectionManager.getCurrentSession;

public class CategoryRepository extends AbstractEntityRepository<Category> {

    public CategoryRepository() {
        super(Category.class);
    }

    // Find Category by Arabic name
    public Category findByNameAr(String nameAr) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Category> criteria =
                builder.createQuery(Category.class);

        Root<Category> root = criteria.from(Category.class);

        criteria.select(root)
                .where(builder.equal(root.get("nameAr"), nameAr));

        return session.createQuery(criteria).uniqueResult();
    }

    // Find Category by English name
    public Category findByNameEn(String nameEn) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Category> criteria =
                builder.createQuery(Category.class);

        Root<Category> root = criteria.from(Category.class);

        criteria.select(root)
                .where(builder.equal(root.get("nameEn"), nameEn));

        return session.createQuery(criteria).uniqueResult();
    }

    // Search Categories by Arabic name
    public List<Category> searchByNameAr(String nameAr) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Category> criteria =
                builder.createQuery(Category.class);

        Root<Category> root = criteria.from(Category.class);

        criteria.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("nameAr")),
                                "%" + nameAr.toLowerCase() + "%"
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Search Categories by English name
    public List<Category> searchByNameEn(String nameEn) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Category> criteria =
                builder.createQuery(Category.class);

        Root<Category> root = criteria.from(Category.class);

        criteria.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("nameEn")),
                                "%" + nameEn.toLowerCase() + "%"
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Search Categories by Arabic description
    public List<Category> searchByDescriptionAr(String description) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Category> criteria =
                builder.createQuery(Category.class);

        Root<Category> root = criteria.from(Category.class);

        criteria.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("descriptionAr")),
                                "%" + description.toLowerCase() + "%"
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Search Categories by English description
    public List<Category> searchByDescriptionEn(String description) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Category> criteria =
                builder.createQuery(Category.class);

        Root<Category> root = criteria.from(Category.class);

        criteria.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("descriptionEn")),
                                "%" + description.toLowerCase() + "%"
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Find Categories by Provider
    public List<Category> findByProvider(Provider provider) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Category> criteria =
                builder.createQuery(Category.class);

        Root<Category> root = criteria.from(Category.class);

        criteria.select(root)
                .where(builder.equal(root.get("provider"), provider));

        return session.createQuery(criteria).getResultList();
    }

    // Find Categories by Provider ID
    public List<Category> findByProviderId(Integer providerId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Category> criteria =
                builder.createQuery(Category.class);

        Root<Category> root = criteria.from(Category.class);

        Join<Category, Provider> providerJoin =
                root.join("provider", JoinType.INNER);

        criteria.select(root)
                .where(builder.equal(providerJoin.get("id"), providerId));

        return session.createQuery(criteria).getResultList();
    }

    // Find Category by English name and Provider ID
    public Category findByNameEnAndProviderId(
            String nameEn, Integer providerId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Category> criteria =
                builder.createQuery(Category.class);

        Root<Category> root = criteria.from(Category.class);

        Join<Category, Provider> providerJoin =
                root.join("provider", JoinType.INNER);

        criteria.select(root)
                .where(
                        builder.and(
                                builder.equal(root.get("nameEn"), nameEn),
                                builder.equal(providerJoin.get("id"), providerId)
                        )
                );

        return session.createQuery(criteria).uniqueResult();
    }

    // Find all Categories ordered by English name
    public List<Category> findAllOrderByNameEn() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Category> criteria =
                builder.createQuery(Category.class);

        Root<Category> root = criteria.from(Category.class);

        criteria.select(root)
                .orderBy(builder.asc(root.get("nameEn")));

        return session.createQuery(criteria).getResultList();
    }

    // Count all Categories
    public Long count() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria =
                builder.createQuery(Long.class);

        Root<Category> root = criteria.from(Category.class);

        criteria.select(builder.count(root));

        return session.createQuery(criteria).getSingleResult();
    }

    // Count Categories by Provider ID
    public Long countByProviderId(Integer providerId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria =
                builder.createQuery(Long.class);

        Root<Category> root = criteria.from(Category.class);

        criteria.select(builder.count(root))
                .where(
                        builder.equal(root.get("provider").get("id"), providerId)
                );

        return session.createQuery(criteria).getSingleResult();
    }

    public Category findByIdAndProviderId(
            Integer categoryId,
            Integer providerId
    ) {
        Session session = getCurrentSession();

        return session.createQuery("""
                        SELECT c
                        FROM Category c
                        WHERE c.id = :categoryId
                          AND c.provider.id = :providerId
                        """, Category.class)
                .setParameter("categoryId", categoryId)
                .setParameter("providerId", providerId)
                .uniqueResult();
    }
}
