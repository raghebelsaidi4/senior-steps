package net.senior.dal.repository;

import net.senior.dal.annotation.Order;
import net.senior.dal.annotation.Consumer;
import net.senior.dal.annotation.Branch;
import net.senior.dal.annotation.Area;
import net.senior.dal.annotation.ConsumerAddress;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.sql.Timestamp;
import java.util.List;

import static net.senior.dal.util.HibernateConnectionManager.getCurrentSession;

public class OrderRepository extends AbstractEntityRepository<Order> {

    public OrderRepository() {
        super(Order.class);
    }

    // Find order by consumer
    public List<Order> findByConsumer(Consumer consumer) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.equal(root.get("consumer"), consumer));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders by consumer ID
    public List<Order> findByConsumerId(Integer consumerId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.equal(root.get("consumer").get("id"), consumerId));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders by branch
    public List<Order> findByBranch(Branch branch) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.equal(root.get("branch"), branch));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders by branch ID
    public List<Order> findByBranchId(Integer branchId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.equal(root.get("branch").get("id"), branchId));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders by area
    public List<Order> findByArea(Area area) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.equal(root.get("area"), area));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders by area ID
    public List<Order> findByAreaId(Integer areaId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.equal(root.get("area").get("id"), areaId));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders by consumer address
    public List<Order> findByConsumerAddress(ConsumerAddress address) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.equal(root.get("consumerAddress"), address));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders by consumer address ID
    public List<Order> findByConsumerAddressId(Integer addressId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.equal(root.get("consumerAddress").get("id"), addressId));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders by status
    public List<Order> findByStatus(String status) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.equal(root.get("status"), status));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders by consumer ID and status
    public List<Order> findByConsumerIdAndStatus(
            Integer consumerId,
            String status
    ) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(
                        builder.equal(root.get("consumer").get("id"), consumerId),
                        builder.equal(root.get("status"), status)
                );

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders created within a date range
    public List<Order> findByOrderAtBetween(
            Timestamp start,
            Timestamp end
    ) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(
                        builder.between(root.get("orderAt"), start, end)
                )
                .orderBy(builder.desc(root.get("orderAt")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders created after a specific date
    public List<Order> findByOrderAtAfter(Timestamp timestamp) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.greaterThan(root.get("orderAt"), timestamp))
                .orderBy(builder.desc(root.get("orderAt")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders created before a specific date
    public List<Order> findByOrderAtBefore(Timestamp timestamp) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.lessThan(root.get("orderAt"), timestamp))
                .orderBy(builder.desc(root.get("orderAt")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders with delivery fees less than or equal to a value
    public List<Order> findByMaxDeliveryFees(Float maxFees) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.le(root.get("deliveryFees"), maxFees));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders containing at least one item
    public List<Order> findOrdersWithItems() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.isNotEmpty(root.get("items")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find orders without items
    public List<Order> findOrdersWithoutItems() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .where(builder.isEmpty(root.get("items")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find all orders ordered by newest first
    public List<Order> findAllOrderByNewest() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .orderBy(builder.desc(root.get("orderAt")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find all orders ordered by oldest first
    public List<Order> findAllOrderByOldest() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Order> query = builder.createQuery(Order.class);

        Root<Order> root = query.from(Order.class);

        query.select(root)
                .orderBy(builder.asc(root.get("orderAt")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Count all orders
    public Long count() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<Order> root = query.from(Order.class);

        query.select(builder.count(root));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count orders by consumer ID
    public Long countByConsumerId(Integer consumerId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<Order> root = query.from(Order.class);

        query.select(builder.count(root))
                .where(builder.equal(root.get("consumer").get("id"), consumerId));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count orders by branch ID
    public Long countByBranchId(Integer branchId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<Order> root = query.from(Order.class);

        query.select(builder.count(root))
                .where(builder.equal(root.get("branch").get("id"), branchId));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count orders by status
    public Long countByStatus(String status) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<Order> root = query.from(Order.class);

        query.select(builder.count(root))
                .where(builder.equal(root.get("status"), status));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }
}
