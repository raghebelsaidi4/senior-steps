package net.senior.spring.bl.manager.order;

import net.senior.common.bean.OrderBean;

import java.sql.Timestamp;
import java.util.List;

public interface OrderManager {

    // Create
    OrderBean createOrder(
            OrderBean orderBean,
            Integer consumerId,
            String lang
    );

    // Cancel by consumer
    OrderBean cancelOrderByConsumer(
            Integer orderId,
            Integer consumerId,
            String lang
    );

    // Update status by provider
    OrderBean updateOrderStatusByProvider(
            Integer orderId,
            Integer providerId,
            String newStatus,
            String lang
    );

    // Find by ID
    OrderBean findOrderByIdForConsumer(
            Integer orderId,
            Integer consumerId,
            String lang
    );

    OrderBean findOrderByIdForProvider(
            Integer orderId,
            Integer providerId,
            String lang
    );

    // Find orders
    List<OrderBean> findOrdersByConsumer(
            Integer consumerId,
            String lang
    );

    List<OrderBean> findOrdersByBranch(
            Integer branchId,
            Integer providerId,
            String lang
    );

    List<OrderBean> findOrdersByStatusForBranch(
            Integer branchId,
            Integer providerId,
            String status,
            String lang
    );

    List<OrderBean> findOrdersByDateRange(
            Timestamp from,
            Timestamp to,
            String lang
    );

    List<OrderBean> findOrdersWithItems(String lang);

    List<OrderBean> findOrdersWithoutItems(String lang);

    List<OrderBean> findAllOrders(String lang);

    // Counts
    Long countOrders();

    Long countOrdersByConsumer(Integer consumerId);

    Long countOrdersByBranch(
            Integer branchId,
            Integer providerId
    );

    Long countOrdersByStatus(String status);
}