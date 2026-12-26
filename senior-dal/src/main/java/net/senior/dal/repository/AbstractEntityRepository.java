
package net.senior.dal.repository;

import net.senior.dal.util.HibernateConnectionManager;

import org.hibernate.Session;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.util.List;

public abstract class AbstractEntityRepository<E> implements CommonRepository<E> {

    private final Class<E> entityType;

    protected AbstractEntityRepository(Class<E> entityType) {
        this.entityType = entityType;
    }

    @Override
    public E add(E entity) {
        Session session = HibernateConnectionManager.getCurrentSession();
        session.persist(entity);
        return entity;
    }

    @Override
    public E update(E entity) {
        Session session = HibernateConnectionManager.getCurrentSession();
        return session.merge(entity);
    }

    @Override
    public void delete(Integer id) {
        Session session = HibernateConnectionManager.getCurrentSession();
        E foundEntity = session.find(entityType, id);
        if (foundEntity != null) {
            session.remove(foundEntity);
        }
    }

    @Override
    public E findById(Integer id) {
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
}
