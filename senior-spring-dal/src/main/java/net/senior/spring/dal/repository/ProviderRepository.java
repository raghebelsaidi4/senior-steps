package net.senior.spring.dal.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import net.senior.spring.dal.entity.Provider;

import java.util.List;

import static net.senior.dal.util.HibernateConnectionManager.getCurrentSession;

public class ProviderRepository extends AbstractEntityRepository<Provider> {

    public ProviderRepository() {
        super(Provider.class);
    }

    // Find provider by Arabic name
    public Provider findByNameAr(String nameAr) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Provider> query = builder.createQuery(Provider.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(root)
                .where(builder.equal(root.get("nameAr"), nameAr));

        return getCurrentSession()
                .createQuery(query)
                .uniqueResult();
    }

    // Find provider by English name
    public Provider findByNameEn(String nameEn) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Provider> query = builder.createQuery(Provider.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(root)
                .where(builder.equal(root.get("nameEn"), nameEn));

        return getCurrentSession()
                .createQuery(query)
                .uniqueResult();
    }

    // Search providers by Arabic name
    public List<Provider> searchByNameAr(String keyword) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Provider> query = builder.createQuery(Provider.class);

        Root<Provider> root = query.from(Provider.class);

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

    // Search providers by English name
    public List<Provider> searchByNameEn(String keyword) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Provider> query = builder.createQuery(Provider.class);

        Root<Provider> root = query.from(Provider.class);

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

    // Find provider by hotline
    public Provider findByHotline(String hotline) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Provider> query = builder.createQuery(Provider.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(root)
                .where(builder.equal(root.get("hotline"), hotline));

        return getCurrentSession()
                .createQuery(query)
                .uniqueResult();
    }

    // Find providers having at least one branch
    public List<Provider> findProvidersWithBranches() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Provider> query = builder.createQuery(Provider.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(root)
                .where(builder.isNotEmpty(root.get("branches")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find providers without branches
    public List<Provider> findProvidersWithoutBranches() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Provider> query = builder.createQuery(Provider.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(root)
                .where(builder.isEmpty(root.get("branches")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find providers having at least one category
    public List<Provider> findProvidersWithCategories() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Provider> query = builder.createQuery(Provider.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(root)
                .where(builder.isNotEmpty(root.get("categories")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find providers without categories
    public List<Provider> findProvidersWithoutCategories() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Provider> query = builder.createQuery(Provider.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(root)
                .where(builder.isEmpty(root.get("categories")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find providers having at least one user
    public List<Provider> findProvidersWithUsers() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Provider> query = builder.createQuery(Provider.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(root)
                .where(builder.isNotEmpty(root.get("providerUsers")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find providers without users
    public List<Provider> findProvidersWithoutUsers() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Provider> query = builder.createQuery(Provider.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(root)
                .where(builder.isEmpty(root.get("providerUsers")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find all providers ordered by Arabic name
    public List<Provider> findAllOrderByNameAr() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Provider> query = builder.createQuery(Provider.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(root)
                .orderBy(builder.asc(root.get("nameAr")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find all providers ordered by English name
    public List<Provider> findAllOrderByNameEn() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Provider> query = builder.createQuery(Provider.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(root)
                .orderBy(builder.asc(root.get("nameEn")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Count all providers
    public Long count() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(builder.count(root));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count providers having branches
    public Long countProvidersWithBranches() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(builder.count(root))
                .where(builder.isNotEmpty(root.get("branches")));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count providers having categories
    public Long countProvidersWithCategories() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(builder.count(root))
                .where(builder.isNotEmpty(root.get("categories")));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count providers having users
    public Long countProvidersWithUsers() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<Provider> root = query.from(Provider.class);

        query.select(builder.count(root))
                .where(builder.isNotEmpty(root.get("providerUsers")));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }
}
