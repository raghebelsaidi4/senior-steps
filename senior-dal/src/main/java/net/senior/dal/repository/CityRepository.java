package net.senior.dal.repository;

import net.senior.dal.annotation.City;
import net.senior.dal.util.HibernateConnectionManager;
import org.hibernate.Session;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Predicate;

import java.util.List;

public class CityRepository extends AbstractEntityRepository<City> {

    public CityRepository() {
        super(City.class);
    }

    // Find all cities
    public List<City> findAll() {

        Session session = HibernateConnectionManager.getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<City> criteria = builder.createQuery(City.class);

        Root<City> root = criteria.from(City.class);

        criteria.select(root);

        return session.createQuery(criteria).getResultList();
    }

    // Find city by Arabic name
    public City findByNameAr(String nameAr) {

        Session session = HibernateConnectionManager.getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<City> criteria = builder.createQuery(City.class);

        Root<City> root = criteria.from(City.class);

        Predicate condition = builder.equal(root.get("nameAr"), nameAr);

        criteria.select(root).where(condition);

        return session.createQuery(criteria).uniqueResult();
    }

    // Find city by English name
    public City findByNameEn(String nameEn) {

        Session session = HibernateConnectionManager.getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<City> criteria = builder.createQuery(City.class);

        Root<City> root = criteria.from(City.class);

        criteria.select(root)
                .where(builder.equal(
                        root.get("nameEn"),
                        nameEn
                ));

        return session.createQuery(criteria).uniqueResult();
    }

    // Search cities by Arabic name
    public List<City> searchByNameAr(String keyword) {

        Session session = HibernateConnectionManager.getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<City> criteria = builder.createQuery(City.class);

        Root<City> root = criteria.from(City.class);

        criteria.select(root)
                .where(builder.like(
                        root.get("nameAr"),
                        "%" + keyword + "%"
                ));

        return session.createQuery(criteria).getResultList();
    }

    // Search cities by English name (case insensitive)
    public List<City> searchByNameEn(String keyword) {

        Session session = HibernateConnectionManager.getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<City> criteria = builder.createQuery(City.class);

        Root<City> root = criteria.from(City.class);

        criteria.select(root)
                .where(builder.like(
                        builder.lower(root.get("nameEn")),
                        "%" + keyword.toLowerCase() + "%"
                ));

        return session.createQuery(criteria).getResultList();
    }

    // Find cities ordered by English name
    public List<City> findAllOrderByNameEn() {

        Session session = HibernateConnectionManager.getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<City> criteria = builder.createQuery(City.class);

        Root<City> root = criteria.from(City.class);

        criteria.select(root)
                .orderBy(builder.asc(root.get("nameEn")));

        return session.createQuery(criteria).getResultList();
    }

    // Count all cities
    public Long count() {

        Session session = HibernateConnectionManager.getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria = builder.createQuery(Long.class);

        Root<City> root = criteria.from(City.class);

        criteria.select(builder.count(root));

        return session.createQuery(criteria).getSingleResult();
    }

    // Delete city by name
    public int deleteByNameEn(String nameEn) {

        Session session = HibernateConnectionManager.getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        var criteria = builder.createCriteriaDelete(City.class);

        Root<City> root = criteria.from(City.class);

        criteria.where(
                builder.equal(root.get("nameEn"), nameEn)
        );

        return session.createMutationQuery(criteria)
                .executeUpdate();
    }
}
