package net.senior.dal.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import net.senior.dal.annotation.Area;
import net.senior.dal.annotation.Branch;
import net.senior.dal.annotation.Provider;
import org.hibernate.Session;

import java.sql.Time;
import java.util.List;

import static net.senior.dal.util.HibernateConnectionManager.getCurrentSession;

public class BranchRepository extends AbstractEntityRepository<Branch> {

    public BranchRepository() {
        super(Branch.class);
    }

    // Find Branch by Arabic name
    public Branch findByNameAr(String nameAr) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Branch> criteria =
                builder.createQuery(Branch.class);

        Root<Branch> root = criteria.from(Branch.class);

        criteria.select(root)
                .where(builder.equal(root.get("nameAr"), nameAr));

        return session.createQuery(criteria).uniqueResult();
    }

    // Find Branch by English name
    public Branch findByNameEn(String nameEn) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Branch> criteria =
                builder.createQuery(Branch.class);

        Root<Branch> root = criteria.from(Branch.class);

        criteria.select(root)
                .where(builder.equal(root.get("nameEn"), nameEn));

        return session.createQuery(criteria).uniqueResult();
    }

    // Find Branch by phone
    public Branch findByPhone(String phone) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Branch> criteria =
                builder.createQuery(Branch.class);

        Root<Branch> root = criteria.from(Branch.class);

        criteria.select(root)
                .where(builder.equal(root.get("phone"), phone));

        return session.createQuery(criteria).uniqueResult();
    }

    // Search Branches by Arabic name
    public List<Branch> searchByNameAr(String nameAr) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Branch> criteria =
                builder.createQuery(Branch.class);

        Root<Branch> root = criteria.from(Branch.class);

        criteria.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("nameAr")),
                                "%" + nameAr.toLowerCase() + "%"
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Search Branches by English name
    public List<Branch> searchByNameEn(String nameEn) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Branch> criteria =
                builder.createQuery(Branch.class);

        Root<Branch> root = criteria.from(Branch.class);

        criteria.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("nameEn")),
                                "%" + nameEn.toLowerCase() + "%"
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Find Branches by Area
    public List<Branch> findByArea(Area area) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Branch> criteria =
                builder.createQuery(Branch.class);

        Root<Branch> root = criteria.from(Branch.class);

        criteria.select(root)
                .where(builder.equal(root.get("area"), area));

        return session.createQuery(criteria).getResultList();
    }

    // Find Branches by Area ID
    public List<Branch> findByAreaId(Integer areaId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Branch> criteria =
                builder.createQuery(Branch.class);

        Root<Branch> root = criteria.from(Branch.class);

        Join<Branch, Area> areaJoin =
                root.join("area", JoinType.INNER);

        criteria.select(root)
                .where(builder.equal(areaJoin.get("id"), areaId));

        return session.createQuery(criteria).getResultList();
    }

    // Find Branches by Provider
    public List<Branch> findByProvider(Provider provider) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Branch> criteria =
                builder.createQuery(Branch.class);

        Root<Branch> root = criteria.from(Branch.class);

        criteria.select(root)
                .where(builder.equal(root.get("provider"), provider));

        return session.createQuery(criteria).getResultList();
    }

    // Find Branches by Provider ID
    public List<Branch> findByProviderId(Integer providerId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Branch> criteria =
                builder.createQuery(Branch.class);

        Root<Branch> root = criteria.from(Branch.class);

        Join<Branch, Provider> providerJoin =
                root.join("provider", JoinType.INNER);

        criteria.select(root)
                .where(builder.equal(providerJoin.get("id"), providerId));

        return session.createQuery(criteria).getResultList();
    }

    // Find Branches by Area ID and Provider ID
    public List<Branch> findByAreaIdAndProviderId(
            Integer areaId, Integer providerId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Branch> criteria =
                builder.createQuery(Branch.class);

        Root<Branch> root = criteria.from(Branch.class);

        Join<Branch, Area> areaJoin =
                root.join("area", JoinType.INNER);

        Join<Branch, Provider> providerJoin =
                root.join("provider", JoinType.INNER);

        criteria.select(root)
                .where(
                        builder.and(
                                builder.equal(areaJoin.get("id"), areaId),
                                builder.equal(providerJoin.get("id"), providerId)
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Find Branches that are open at a specific time
    public List<Branch> findOpenAt(Time time) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Branch> criteria =
                builder.createQuery(Branch.class);

        Root<Branch> root = criteria.from(Branch.class);

        criteria.select(root)
                .where(
                        builder.and(
                                builder.lessThanOrEqualTo(root.get("openAt"), time),
                                builder.greaterThan(root.get("closeAt"), time)
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Find all Branches ordered by English name
    public List<Branch> findAllOrderByNameEn() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Branch> criteria =
                builder.createQuery(Branch.class);

        Root<Branch> root = criteria.from(Branch.class);

        criteria.select(root)
                .orderBy(builder.asc(root.get("nameEn")));

        return session.createQuery(criteria).getResultList();
    }

    // Count all Branches
    public Long count() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria =
                builder.createQuery(Long.class);

        Root<Branch> root = criteria.from(Branch.class);

        criteria.select(builder.count(root));

        return session.createQuery(criteria).getSingleResult();
    }

    // Count Branches by Area ID
    public Long countByAreaId(Integer areaId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria =
                builder.createQuery(Long.class);

        Root<Branch> root = criteria.from(Branch.class);

        criteria.select(builder.count(root))
                .where(
                        builder.equal(root.get("area").get("id"), areaId)
                );

        return session.createQuery(criteria).getSingleResult();
    }

    // Count Branches by Provider ID
    public Long countByProviderId(Integer providerId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria =
                builder.createQuery(Long.class);

        Root<Branch> root = criteria.from(Branch.class);

        criteria.select(builder.count(root))
                .where(
                        builder.equal(root.get("provider").get("id"), providerId)
                );

        return session.createQuery(criteria).getSingleResult();
    }
}

