package net.senior.spring.dal.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import net.senior.spring.dal.entity.Order;
import net.senior.spring.dal.entity.OrderItem;
import net.senior.spring.dal.entity.Product;

import java.util.List;

import static net.senior.dal.util.HibernateConnectionManager.getCurrentSession;

public class OrderItemRepository extends AbstractEntityRepository<OrderItem> {

    public OrderItemRepository() {
        super(OrderItem.class);
    }

    // Find order items by order
    public List<OrderItem> findByOrder(Order order) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<OrderItem> query = builder.createQuery(OrderItem.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(root)
                .where(builder.equal(root.get("order"), order));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find order items by order ID
    public List<OrderItem> findByOrderId(Integer orderId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<OrderItem> query = builder.createQuery(OrderItem.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(root)
                .where(builder.equal(root.get("order").get("id"), orderId));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find order items by product
    public List<OrderItem> findByProduct(Product product) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<OrderItem> query = builder.createQuery(OrderItem.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(root)
                .where(builder.equal(root.get("product"), product));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find order items by product ID
    public List<OrderItem> findByProductId(Integer productId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<OrderItem> query = builder.createQuery(OrderItem.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(root)
                .where(builder.equal(root.get("product").get("id"), productId));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find an order item by order ID and product ID
    public List<OrderItem> findByOrderIdAndProductId(
            Integer orderId,
            Integer productId
    ) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<OrderItem> query = builder.createQuery(OrderItem.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(root)
                .where(
                        builder.equal(root.get("order").get("id"), orderId),
                        builder.equal(root.get("product").get("id"), productId)
                );

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find order items by quantity
    public List<OrderItem> findByQuantity(Integer quantity) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<OrderItem> query = builder.createQuery(OrderItem.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(root)
                .where(builder.equal(root.get("quantity"), quantity));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find order items with quantity greater than or equal to a value
    public List<OrderItem> findByMinQuantity(Integer minQuantity) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<OrderItem> query = builder.createQuery(OrderItem.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(root)
                .where(builder.ge(root.get("quantity"), minQuantity));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find order items by price
    public List<OrderItem> findByPrice(Float price) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<OrderItem> query = builder.createQuery(OrderItem.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(root)
                .where(builder.equal(root.get("price"), price));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find order items with price less than or equal to a value
    public List<OrderItem> findByMaxPrice(Float maxPrice) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<OrderItem> query = builder.createQuery(OrderItem.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(root)
                .where(builder.le(root.get("price"), maxPrice));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find order items with price greater than or equal to a value
    public List<OrderItem> findByMinPrice(Float minPrice) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<OrderItem> query = builder.createQuery(OrderItem.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(root)
                .where(builder.ge(root.get("price"), minPrice));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find order items within a price range
    public List<OrderItem> findByPriceBetween(Float minPrice, Float maxPrice) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<OrderItem> query = builder.createQuery(OrderItem.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(root)
                .where(builder.between(root.get("price"), minPrice, maxPrice));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find all order items ordered by price ascending
    public List<OrderItem> findAllOrderByPrice() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<OrderItem> query = builder.createQuery(OrderItem.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(root)
                .orderBy(builder.asc(root.get("price")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Find all order items ordered by quantity descending
    public List<OrderItem> findAllOrderByQuantityDesc() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<OrderItem> query = builder.createQuery(OrderItem.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(root)
                .orderBy(builder.desc(root.get("quantity")));

        return getCurrentSession()
                .createQuery(query)
                .getResultList();
    }

    // Count all order items
    public Long count() {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(builder.count(root));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count order items by order ID
    public Long countByOrderId(Integer orderId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(builder.count(root))
                .where(builder.equal(root.get("order").get("id"), orderId));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }

    // Count order items by product ID
    public Long countByProductId(Integer productId) {
        CriteriaBuilder builder = getCurrentSession().getCriteriaBuilder();
        CriteriaQuery<Long> query = builder.createQuery(Long.class);

        Root<OrderItem> root = query.from(OrderItem.class);

        query.select(builder.count(root))
                .where(builder.equal(root.get("product").get("id"), productId));

        return getCurrentSession()
                .createQuery(query)
                .getSingleResult();
    }
}
