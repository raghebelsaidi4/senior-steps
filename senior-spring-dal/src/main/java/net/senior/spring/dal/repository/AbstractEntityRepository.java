package net.senior.spring.dal.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;


public abstract class AbstractEntityRepository<E> implements CommonRepository<E> {

    private final Class<E> entityType;

    @Autowired
    private SessionFactory sessionFactory;

    public SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    protected AbstractEntityRepository(Class<E> entityType) {
        this.entityType = Objects.requireNonNull(
                entityType,
                "Entity type cannot be null"
        );
    }

    @Override
    public E add(E entity) {

        getCurrentSession().persist(entity);
        return entity;
    }

    @Override
    public E update(E entity) {

        Objects.requireNonNull(entity, "Entity cannot be null");

        Session session = HibernateConnectionManager.getCurrentSession();

        return session.merge(entity);
    }

    @Override
    public void delete(Integer id) {

        Objects.requireNonNull(id, "Entity ID cannot be null");

        Session session = HibernateConnectionManager.getCurrentSession();

        E entity = session.find(entityType, id);

        if (entity != null) {
            session.remove(entity);
        }
    }

    @Override
    public E findById(Integer id) {

        Objects.requireNonNull(id, "Entity ID cannot be null");

        Session session = HibernateConnectionManager.getCurrentSession();

        return session.find(entityType, id);
    }

    @Override
    public List<E> findAll() {

        Session session = HibernateConnectionManager.getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<E> criteria = builder.createQuery(entityType);

        Root<E> root = criteria.from(entityType);

        criteria.select(root);

        return session.createQuery(criteria).getResultList();
    }

    protected Session getCurrentSession(){
        return this.sessionFactory.getCurrentSession();
    }
}
