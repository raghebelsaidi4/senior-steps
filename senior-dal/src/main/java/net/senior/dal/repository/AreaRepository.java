package net.senior.dal.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;

import net.senior.dal.annotation.Area;
import net.senior.dal.annotation.City;

import org.hibernate.Session;

import java.util.List;

import static net.senior.dal.util.HibernateConnectionManager.getCurrentSession;

public class AreaRepository extends AbstractEntityRepository<Area> {

    public AreaRepository() {
        super(Area.class);
    }

    // Find Area by Arabic name
    public Area findByNameAr(String nameAr) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Area> criteria =
                builder.createQuery(Area.class);

        Root<Area> root = criteria.from(Area.class);

        criteria.select(root)
                .where(builder.equal(root.get("nameAr"), nameAr));

        return session.createQuery(criteria).uniqueResult();
    }

    // Find Area by English name
    public Area findByNameEn(String nameEn) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Area> criteria =
                builder.createQuery(Area.class);

        Root<Area> root = criteria.from(Area.class);

        criteria.select(root)
                .where(builder.equal(root.get("nameEn"), nameEn));

        return session.createQuery(criteria).uniqueResult();
    }

    // Find Area by Arabic name and City ID
    public Area findByNameArAndCityId(
            String nameAr,
            Integer cityId
    ) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Area> criteria =
                builder.createQuery(Area.class);

        Root<Area> root = criteria.from(Area.class);

        criteria.select(root)
                .where(
                        builder.and(
                                builder.equal(root.get("nameAr"), nameAr),
                                builder.equal(root.get("city").get("id"), cityId)
                        )
                );

        return session.createQuery(criteria).uniqueResult();
    }

    // Find Area by English name and City ID
    public Area findByNameEnAndCityId(
            String nameEn,
            Integer cityId
    ) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Area> criteria =
                builder.createQuery(Area.class);

        Root<Area> root = criteria.from(Area.class);

        criteria.select(root)
                .where(
                        builder.and(
                                builder.equal(root.get("nameEn"), nameEn),
                                builder.equal(root.get("city").get("id"), cityId)
                        )
                );

        return session.createQuery(criteria).uniqueResult();
    }

    // Search Areas by Arabic name
    public List<Area> searchByNameAr(String nameAr) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Area> criteria =
                builder.createQuery(Area.class);

        Root<Area> root = criteria.from(Area.class);

        criteria.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("nameAr")),
                                "%" + nameAr.toLowerCase() + "%"
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Search Areas by English name
    public List<Area> searchByNameEn(String nameEn) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Area> criteria =
                builder.createQuery(Area.class);

        Root<Area> root = criteria.from(Area.class);

        criteria.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("nameEn")),
                                "%" + nameEn.toLowerCase() + "%"
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Find all Areas belonging to a specific City
    public List<Area> findByCity(City city) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Area> criteria =
                builder.createQuery(Area.class);

        Root<Area> root = criteria.from(Area.class);

        criteria.select(root)
                .where(builder.equal(root.get("city"), city));

        return session.createQuery(criteria).getResultList();
    }

    // Find all Areas belonging to a specific City ID
    public List<Area> findByCityId(Integer cityId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Area> criteria =
                builder.createQuery(Area.class);

        Root<Area> root = criteria.from(Area.class);

        Join<Area, City> cityJoin =
                root.join("city", JoinType.INNER);

        criteria.select(root)
                .where(builder.equal(cityJoin.get("id"), cityId));

        return session.createQuery(criteria).getResultList();
    }

    // Find Area by ID and City ID
    public Area findByIdAndCityId(
            Integer areaId,
            Integer cityId
    ) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Area> criteria =
                builder.createQuery(Area.class);

        Root<Area> root = criteria.from(Area.class);

        criteria.select(root)
                .where(
                        builder.and(
                                builder.equal(root.get("id"), areaId),
                                builder.equal(root.get("city").get("id"), cityId)
                        )
                );

        return session.createQuery(criteria).uniqueResult();
    }

    // Find Area by name and City ID (English)
    public Area findByNameEnAndCityIdLegacy(
            String nameEn,
            Integer cityId
    ) {
        return findByNameEnAndCityId(nameEn, cityId);
    }

    // Find all Areas ordered by English name
    public List<Area> findAllOrderByNameEn() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Area> criteria =
                builder.createQuery(Area.class);

        Root<Area> root = criteria.from(Area.class);

        criteria.select(root)
                .orderBy(builder.asc(root.get("nameEn")));

        return session.createQuery(criteria).getResultList();
    }

    // Find all Areas ordered by Arabic name
    public List<Area> findAllOrderByNameAr() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Area> criteria =
                builder.createQuery(Area.class);

        Root<Area> root = criteria.from(Area.class);

        criteria.select(root)
                .orderBy(builder.asc(root.get("nameAr")));

        return session.createQuery(criteria).getResultList();
    }

    // Count all Areas
    public Long count() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria =
                builder.createQuery(Long.class);

        Root<Area> root = criteria.from(Area.class);

        criteria.select(builder.count(root));

        return session.createQuery(criteria).getSingleResult();
    }

    // Count Areas belonging to a specific City
    public Long countByCityId(Integer cityId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria =
                builder.createQuery(Long.class);

        Root<Area> root = criteria.from(Area.class);

        criteria.select(builder.count(root))
                .where(
                        builder.equal(
                                root.get("city").get("id"),
                                cityId
                        )
                );

        return session.createQuery(criteria).getSingleResult();
    }
}
