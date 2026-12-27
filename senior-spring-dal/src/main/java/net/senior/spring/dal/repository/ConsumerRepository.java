package net.senior.spring.dal.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import net.senior.spring.dal.entity.Consumer;
import org.hibernate.Session;

import java.util.List;

import static net.senior.dal.util.HibernateConnectionManager.getCurrentSession;

public class ConsumerRepository extends AbstractEntityRepository<Consumer> {

    public ConsumerRepository() {
        super(Consumer.class);
    }

    // Find Consumer by email
    public Consumer findByEmail(String email) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Consumer> criteria =
                builder.createQuery(Consumer.class);

        Root<Consumer> root = criteria.from(Consumer.class);

        criteria.select(root)
                .where(builder.equal(root.get("email"), email));

        return session.createQuery(criteria).uniqueResult();
    }

    // Find Consumer by phone
    public Consumer findByPhone(String phone) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Consumer> criteria =
                builder.createQuery(Consumer.class);

        Root<Consumer> root = criteria.from(Consumer.class);

        criteria.select(root)
                .where(builder.equal(root.get("phone"), phone));

        return session.createQuery(criteria).uniqueResult();
    }

    // Find Consumer by email and password
    public Consumer findByEmailAndPassword(
            String email, String password) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Consumer> criteria =
                builder.createQuery(Consumer.class);

        Root<Consumer> root = criteria.from(Consumer.class);

        criteria.select(root)
                .where(
                        builder.and(
                                builder.equal(root.get("email"), email),
                                builder.equal(root.get("password"), password)
                        )
                );

        return session.createQuery(criteria).uniqueResult();
    }

    // Find Consumer by fullname
    public List<Consumer> findByFullname(String fullname) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Consumer> criteria =
                builder.createQuery(Consumer.class);

        Root<Consumer> root = criteria.from(Consumer.class);

        criteria.select(root)
                .where(builder.equal(root.get("fullname"), fullname));

        return session.createQuery(criteria).getResultList();
    }

    // Search Consumers by fullname
    public List<Consumer> searchByFullname(String fullname) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Consumer> criteria =
                builder.createQuery(Consumer.class);

        Root<Consumer> root = criteria.from(Consumer.class);

        criteria.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("fullname")),
                                "%" + fullname.toLowerCase() + "%"
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Find Consumers by gender
    public List<Consumer> findByGender(String gender) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Consumer> criteria =
                builder.createQuery(Consumer.class);

        Root<Consumer> root = criteria.from(Consumer.class);

        criteria.select(root)
                .where(builder.equal(root.get("gender"), gender));

        return session.createQuery(criteria).getResultList();
    }

    // Find all Consumers ordered by fullname
    public List<Consumer> findAllOrderByFullname() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Consumer> criteria =
                builder.createQuery(Consumer.class);

        Root<Consumer> root = criteria.from(Consumer.class);

        criteria.select(root)
                .orderBy(builder.asc(root.get("fullname")));

        return session.createQuery(criteria).getResultList();
    }

    // Find Consumers who have at least one address
    public List<Consumer> findConsumersWithAddresses() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Consumer> criteria =
                builder.createQuery(Consumer.class);

        Root<Consumer> root = criteria.from(Consumer.class);

        root.join("addresses", JoinType.INNER);

        criteria.select(root).distinct(true);

        return session.createQuery(criteria).getResultList();
    }

    // Find Consumers who have no addresses
    public List<Consumer> findConsumersWithoutAddresses() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Consumer> criteria =
                builder.createQuery(Consumer.class);

        Root<Consumer> root = criteria.from(Consumer.class);

        root.join("addresses", JoinType.LEFT);

        criteria.select(root)
                .where(builder.isEmpty(root.get("addresses")));

        return session.createQuery(criteria).getResultList();
    }

    // Find Consumers who have at least one order
    public List<Consumer> findConsumersWithOrders() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Consumer> criteria =
                builder.createQuery(Consumer.class);

        Root<Consumer> root = criteria.from(Consumer.class);

        root.join("orders", JoinType.INNER);

        criteria.select(root).distinct(true);

        return session.createQuery(criteria).getResultList();
    }

    // Find Consumers who have no orders
    public List<Consumer> findConsumersWithoutOrders() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Consumer> criteria =
                builder.createQuery(Consumer.class);

        Root<Consumer> root = criteria.from(Consumer.class);

        criteria.select(root)
                .where(builder.isEmpty(root.get("orders")));

        return session.createQuery(criteria).getResultList();
    }

    // Count all Consumers
    public Long count() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria =
                builder.createQuery(Long.class);

        Root<Consumer> root = criteria.from(Consumer.class);

        criteria.select(builder.count(root));

        return session.createQuery(criteria).getSingleResult();
    }

    // Count Consumers by gender
    public Long countByGender(String gender) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria =
                builder.createQuery(Long.class);

        Root<Consumer> root = criteria.from(Consumer.class);

        criteria.select(builder.count(root))
                .where(builder.equal(root.get("gender"), gender));

        return session.createQuery(criteria).getSingleResult();
    }
}
