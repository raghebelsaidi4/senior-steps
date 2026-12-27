package net.senior.spring.dal.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import net.senior.spring.dal.entity.City;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Locale;

@Repository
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

        criteria.select(root)
                .where(builder.equal(root.get("nameAr"), nameAr));

        return session.createQuery(criteria).uniqueResult();
    }

    // Find city by English name
    public City findByNameEn(String nameEn) {

        Session session = HibernateConnectionManager.getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<City> criteria = builder.createQuery(City.class);

        Root<City> root = criteria.from(City.class);

        criteria.select(root)
                .where(builder.equal(root.get("nameEn"), nameEn));

        return session.createQuery(criteria).uniqueResult();
    }

    // Search cities by Arabic name
    public List<City> searchByNameAr(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return List.of();
        }

        Session session = HibernateConnectionManager.getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<City> criteria = builder.createQuery(City.class);

        Root<City> root = criteria.from(City.class);

        Predicate condition = builder.like(
                root.get("nameAr"),
                "%" + keyword.trim() + "%"
        );

        criteria.select(root).where(condition);

        return session.createQuery(criteria).getResultList();
    }

    // Search cities by English name (case insensitive)
    public List<City> searchByNameEn(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return List.of();
        }

        Session session = HibernateConnectionManager.getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<City> criteria = builder.createQuery(City.class);

        Root<City> root = criteria.from(City.class);

        String normalizedKeyword = keyword.trim().toLowerCase(Locale.ROOT);

        Predicate condition = builder.like(
                builder.lower(root.get("nameEn")),
                "%" + normalizedKeyword + "%"
        );

        criteria.select(root).where(condition);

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

    // Delete city by English name
    public int deleteByNameEn(String nameEn) {

        Session session = HibernateConnectionManager.getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        var criteria = builder.createCriteriaDelete(City.class);

        Root<City> root = criteria.from(City.class);

        criteria.where(builder.equal(root.get("nameEn"), nameEn));

        return session.createMutationQuery(criteria).executeUpdate();
    }
}
