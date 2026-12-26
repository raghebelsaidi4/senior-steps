package net.senior.dal.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Root;
import net.senior.dal.annotation.City;
import net.senior.dal.annotation.Consumer;
import net.senior.dal.annotation.ConsumerAddress;
import org.hibernate.Session;

import java.util.List;

import static net.senior.dal.util.HibernateConnectionManager.getCurrentSession;

public class ConsumerAddressRepository
        extends AbstractEntityRepository<ConsumerAddress> {

    public ConsumerAddressRepository() {
        super(ConsumerAddress.class);
    }

    // Find ConsumerAddress by Consumer ID
    public List<ConsumerAddress> findByConsumerId(Integer consumerId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(root)
                .where(
                        builder.equal(root.get("consumer").get("id"), consumerId)
                );

        return session.createQuery(criteria).getResultList();
    }

    // Find ConsumerAddress by Consumer
    public List<ConsumerAddress> findByConsumer(Consumer consumer) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(root)
                .where(builder.equal(root.get("consumer"), consumer));

        return session.createQuery(criteria).getResultList();
    }

    // Find ConsumerAddress by City ID
    public List<ConsumerAddress> findByCityId(Integer cityId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        Join<ConsumerAddress, City> cityJoin =
                root.join("city", JoinType.INNER);

        criteria.select(root)
                .where(builder.equal(cityJoin.get("id"), cityId));

        return session.createQuery(criteria).getResultList();
    }

    // Find ConsumerAddress by City
    public List<ConsumerAddress> findByCity(City city) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(root)
                .where(builder.equal(root.get("city"), city));

        return session.createQuery(criteria).getResultList();
    }

    // Find ConsumerAddress by Label
    public List<ConsumerAddress> findByLabel(String label) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(root)
                .where(builder.equal(root.get("label"), label));

        return session.createQuery(criteria).getResultList();
    }

    // Find ConsumerAddress by Consumer ID and Label
    public ConsumerAddress findByConsumerIdAndLabel(
            Integer consumerId, String label) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(root)
                .where(
                        builder.and(
                                builder.equal(
                                        root.get("consumer").get("id"), consumerId
                                ),
                                builder.equal(root.get("label"), label)
                        )
                );

        return session.createQuery(criteria).uniqueResult();
    }

    // Find active ConsumerAddresses
    public List<ConsumerAddress> findAllActive() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(root)
                .where(builder.isTrue(root.get("active")));

        return session.createQuery(criteria).getResultList();
    }

    // Find ConsumerAddresses by active status
    public List<ConsumerAddress> findByActive(Boolean active) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(root)
                .where(builder.equal(root.get("active"), active));

        return session.createQuery(criteria).getResultList();
    }

    // Find active addresses of a specific Consumer
    public List<ConsumerAddress> findActiveByConsumerId(
            Integer consumerId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(root)
                .where(
                        builder.and(
                                builder.equal(
                                        root.get("consumer").get("id"), consumerId
                                ),
                                builder.isTrue(root.get("active"))
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Search ConsumerAddresses by street
    public List<ConsumerAddress> searchByStreet(String street) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("street")),
                                "%" + street.toLowerCase() + "%"
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Search ConsumerAddresses by landmark
    public List<ConsumerAddress> searchByLandmark(String landmark) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(root)
                .where(
                        builder.like(
                                builder.lower(root.get("landmark")),
                                "%" + landmark.toLowerCase() + "%"
                        )
                );

        return session.createQuery(criteria).getResultList();
    }

    // Find ConsumerAddresses that have Orders
    public List<ConsumerAddress> findAddressesWithOrders() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        root.join("orders", JoinType.INNER);

        criteria.select(root).distinct(true);

        return session.createQuery(criteria).getResultList();
    }

    // Find ConsumerAddresses without Orders
    public List<ConsumerAddress> findAddressesWithoutOrders() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(root)
                .where(builder.isEmpty(root.get("orders")));

        return session.createQuery(criteria).getResultList();
    }

    // Find all ConsumerAddresses ordered by Label
    public List<ConsumerAddress> findAllOrderByLabel() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<ConsumerAddress> criteria =
                builder.createQuery(ConsumerAddress.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(root)
                .orderBy(builder.asc(root.get("label")));

        return session.createQuery(criteria).getResultList();
    }

    // Count all ConsumerAddresses
    public Long count() {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria =
                builder.createQuery(Long.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(builder.count(root));

        return session.createQuery(criteria).getSingleResult();
    }

    // Count ConsumerAddresses by Consumer ID
    public Long countByConsumerId(Integer consumerId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria =
                builder.createQuery(Long.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(builder.count(root))
                .where(
                        builder.equal(root.get("consumer").get("id"), consumerId)
                );

        return session.createQuery(criteria).getSingleResult();
    }

    // Count ConsumerAddresses by City ID
    public Long countByCityId(Integer cityId) {

        Session session = getCurrentSession();

        CriteriaBuilder builder = session.getCriteriaBuilder();

        CriteriaQuery<Long> criteria =
                builder.createQuery(Long.class);

        Root<ConsumerAddress> root =
                criteria.from(ConsumerAddress.class);

        criteria.select(builder.count(root))
                .where(
                        builder.equal(root.get("city").get("id"), cityId)
                );

        return session.createQuery(criteria).getSingleResult();
    }
}
