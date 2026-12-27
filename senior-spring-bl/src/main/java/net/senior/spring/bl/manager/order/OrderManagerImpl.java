package net.senior.spring.bl.manager.order;

import net.senior.spring.bl.exception.ResourceNotFoundException;
import net.senior.spring.bl.exception.ValidationException;
import net.senior.spring.bl.transformer.OrderTransformer;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import net.senior.common.bean.OrderBean;
import net.senior.common.bean.OrderItemBean;
import net.senior.spring.dal.entity.*;
import net.senior.spring.dal.repository.*;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
@Transactional
public class OrderManagerImpl implements OrderManager {

    private static final String PENDING = "PENDING";
    private static final String CONFIRMED = "CONFIRMED";
    private static final String PREPARING = "PREPARING";
    private static final String OUT_FOR_DELIVERY = "OUT_FOR_DELIVERY";
    private static final String DELIVERED = "DELIVERED";
    private static final String CANCELLED = "CANCELLED";

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ConsumerRepository consumerRepository;
    private final BranchRepository branchRepository;
    private final AreaRepository areaRepository;
    private final ConsumerAddressRepository consumerAddressRepository;
    private final DeliveryAreaRepository deliveryAreaRepository;
    private final ProductRepository productRepository;

    private final OrderTransformer orderTransformer;

    @Autowired
    public OrderManagerImpl(
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            ConsumerRepository consumerRepository,
            BranchRepository branchRepository,
            AreaRepository areaRepository,
            ConsumerAddressRepository consumerAddressRepository,
            DeliveryAreaRepository deliveryAreaRepository,
            ProductRepository productRepository,
            OrderTransformer orderTransformer
    ) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.consumerRepository = consumerRepository;
        this.branchRepository = branchRepository;
        this.areaRepository = areaRepository;
        this.consumerAddressRepository = consumerAddressRepository;
        this.deliveryAreaRepository = deliveryAreaRepository;
        this.productRepository = productRepository;
        this.orderTransformer = orderTransformer;
    }


    // =========================================================
    // CREATE ORDER
    // =========================================================

    @Override
    public OrderBean createOrder(
            OrderBean orderBean,
            Integer consumerId,
            String lang
    ) {
        validateOrderInput(orderBean, consumerId, lang);

        Consumer consumer = consumerRepository.findById(consumerId);

        if (consumer == null) {
            throw new ResourceNotFoundException(
                    "Consumer not found: " + consumerId
            );
        }

        Branch branch = branchRepository.findById(
                orderBean.getBranchId()
        );

        if (branch == null) {
            throw new ResourceNotFoundException(
                    "Branch not found: " + orderBean.getBranchId()
            );
        }

        if (branch.getProvider() == null
                || branch.getProvider().getId() == null) {
            throw new ValidationException(
                    "Branch is not associated with a provider"
            );
        }

        Integer providerId = branch.getProvider().getId();

        Area area = areaRepository.findById(
                orderBean.getAreaId()
        );

        if (area == null) {
            throw new ResourceNotFoundException(
                    "Area not found: " + orderBean.getAreaId()
            );
        }

        ConsumerAddress address =
                consumerAddressRepository.findById(
                        orderBean.getConsumerAddressId()
                );

        if (address == null) {
            throw new ResourceNotFoundException(
                    "Consumer address not found: "
                            + orderBean.getConsumerAddressId()
            );
        }

        if (address.getConsumer() == null
                || !consumerId.equals(address.getConsumer().getId())) {
            throw new ValidationException(
                    "The selected address does not belong to this consumer"
            );
        }

        List<DeliveryArea> deliveryAreas =
                deliveryAreaRepository.findByBranchIdAndAreaId(
                        branch.getId(),
                        area.getId()
                );

        if (deliveryAreas == null || deliveryAreas.isEmpty()) {
            throw new ValidationException(
                    "This branch does not deliver to the selected area"
            );
        }

        DeliveryArea deliveryArea = deliveryAreas.get(0);

        if (deliveryArea.getDeliveryFees() == null
                || deliveryArea.getDeliveryFees() < 0) {
            throw new ValidationException(
                    "Invalid delivery fees configuration"
            );
        }

        Order order = new Order();

        order.setOrderAt(
                new Timestamp(System.currentTimeMillis())
        );
        order.setStatus(PENDING);
        order.setDeliveryFees(deliveryArea.getDeliveryFees());
        order.setConsumer(consumer);
        order.setBranch(branch);
        order.setArea(area);
        order.setConsumerAddress(address);

        orderRepository.add(order);

        Set<Integer> productIds = new HashSet<>();

        for (OrderItemBean itemBean : orderBean.getItems()) {

            if (itemBean == null) {
                throw new ValidationException(
                        "Order item cannot be null"
                );
            }

            Integer productId = itemBean.getProductId();
            Integer quantity = itemBean.getQuantity();

            if (productId == null || productId <= 0) {
                throw new ValidationException(
                        "Invalid product ID"
                );
            }

            if (quantity == null || quantity <= 0) {
                throw new ValidationException(
                        "Product quantity must be greater than zero"
                );
            }

            if (!productIds.add(productId)) {
                throw new ValidationException(
                        "Duplicate product in order: " + productId
                );
            }

            Product product =
                    productRepository.findByIdAndProviderId(
                            productId,
                            providerId
                    );

            if (product == null) {
                throw new ResourceNotFoundException(
                        "Product not found for this provider: "
                                + productId
                );
            }

            if (!Boolean.TRUE.equals(product.getActive())) {
                throw new ValidationException(
                        "Product is not active: " + productId
                );
            }

            if (product.getPrice() == null
                    || product.getPrice() < 0) {
                throw new ValidationException(
                        "Invalid product price: " + productId
                );
            }

            OrderItem orderItem = new OrderItem();

            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(quantity);

            // Snapshot of the product price at order time.
            orderItem.setPrice(product.getPrice());

            orderItemRepository.add(orderItem);

            order.getItems().add(orderItem);
        }

        return orderTransformer.transformFromEntityToBean(
                order,
                lang
        );
    }

    // =========================================================
    // CANCEL ORDER BY CONSUMER
    // =========================================================

    @Override
    public OrderBean cancelOrderByConsumer(
            Integer orderId,
            Integer consumerId,
            String lang
    ) {
        validateId(orderId, "Order ID");
        validateId(consumerId, "Consumer ID");
        validateLanguage(lang);

        Order order = getOrderById(orderId);

        if (order.getConsumer() == null
                || !consumerId.equals(order.getConsumer().getId())) {
            throw new ValidationException(
                    "This order does not belong to this consumer"
            );
        }

        if (!PENDING.equals(order.getStatus())) {
            throw new ValidationException(
                    "Consumer can cancel only pending orders"
            );
        }

        order.setStatus(CANCELLED);

        orderRepository.update(order);

        return orderTransformer.transformFromEntityToBean(
                order,
                lang
        );
    }

    // =========================================================
    // UPDATE ORDER STATUS BY PROVIDER
    // =========================================================

    @Override
    public OrderBean updateOrderStatusByProvider(
            Integer orderId,
            Integer providerId,
            String newStatus,
            String lang
    ) {
        validateId(orderId, "Order ID");
        validateId(providerId, "Provider ID");
        validateLanguage(lang);

        String normalizedStatus = normalizeStatus(newStatus);

        Order order = getOrderById(orderId);

        validateProviderOwnership(order, providerId);

        validateStatusTransition(
                order.getStatus(),
                normalizedStatus
        );

        order.setStatus(normalizedStatus);

        orderRepository.update(order);

        return orderTransformer.transformFromEntityToBean(
                order,
                lang
        );
    }

    // =========================================================
    // FIND ORDER BY ID FOR CONSUMER
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public OrderBean findOrderByIdForConsumer(
            Integer orderId,
            Integer consumerId,
            String lang
    ) {
        validateId(orderId, "Order ID");
        validateId(consumerId, "Consumer ID");
        validateLanguage(lang);

        Order order = getOrderById(orderId);

        if (order.getConsumer() == null
                || !consumerId.equals(order.getConsumer().getId())) {
            throw new ValidationException(
                    "This order does not belong to this consumer"
            );
        }

        return orderTransformer.transformFromEntityToBean(
                order,
                lang
        );
    }

    // =========================================================
    // FIND ORDER BY ID FOR PROVIDER
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public OrderBean findOrderByIdForProvider(
            Integer orderId,
            Integer providerId,
            String lang
    ) {
        validateId(orderId, "Order ID");
        validateId(providerId, "Provider ID");
        validateLanguage(lang);

        Order order = getOrderById(orderId);

        validateProviderOwnership(order, providerId);

        return orderTransformer.transformFromEntityToBean(
                order,
                lang
        );
    }

    // =========================================================
    // FIND ORDERS BY CONSUMER
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<OrderBean> findOrdersByConsumer(
            Integer consumerId,
            String lang
    ) {
        validateId(consumerId, "Consumer ID");
        validateLanguage(lang);

        Consumer consumer = consumerRepository.findById(consumerId);

        if (consumer == null) {
            throw new ResourceNotFoundException(
                    "Consumer not found: " + consumerId
            );
        }

        List<Order> orders =
                orderRepository.findByConsumerId(consumerId);

        return transformOrders(orders, lang);
    }

    // =========================================================
    // FIND ORDERS BY BRANCH
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<OrderBean> findOrdersByBranch(
            Integer branchId,
            Integer providerId,
            String lang
    ) {
        validateId(branchId, "Branch ID");
        validateId(providerId, "Provider ID");
        validateLanguage(lang);

        Branch branch = getOwnedBranch(branchId, providerId);

        List<Order> orders =
                orderRepository.findByBranchId(branch.getId());

        return transformOrders(orders, lang);
    }

    // =========================================================
    // FIND ORDERS BY STATUS FOR BRANCH
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<OrderBean> findOrdersByStatusForBranch(
            Integer branchId,
            Integer providerId,
            String status,
            String lang
    ) {
        validateId(branchId, "Branch ID");
        validateId(providerId, "Provider ID");
        validateLanguage(lang);

        String normalizedStatus = normalizeStatus(status);

        Branch branch = getOwnedBranch(branchId, providerId);

        List<Order> orders =
                orderRepository.findByBranchId(branch.getId());

        List<Order> filteredOrders = new ArrayList<>();

        for (Order order : orders) {
            if (normalizedStatus.equals(order.getStatus())) {
                filteredOrders.add(order);
            }
        }

        return transformOrders(filteredOrders, lang);
    }

    // =========================================================
    // FIND ORDERS BY DATE RANGE
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<OrderBean> findOrdersByDateRange(
            Timestamp from,
            Timestamp to,
            String lang
    ) {
        validateLanguage(lang);

        if (from == null || to == null) {
            throw new ValidationException(
                    "Both date range boundaries are required"
            );
        }

        if (from.after(to)) {
            throw new ValidationException(
                    "Start date cannot be after end date"
            );
        }

        List<Order> orders =
                orderRepository.findByOrderAtBetween(from, to);

        return transformOrders(orders, lang);
    }

    // =========================================================
    // FIND ORDERS WITH ITEMS
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<OrderBean> findOrdersWithItems(String lang) {
        validateLanguage(lang);

        List<Order> orders =
                orderRepository.findOrdersWithItems();

        return transformOrders(orders, lang);
    }

    // =========================================================
    // FIND ORDERS WITHOUT ITEMS
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<OrderBean> findOrdersWithoutItems(String lang) {
        validateLanguage(lang);

        List<Order> orders =
                orderRepository.findOrdersWithoutItems();

        return transformOrders(orders, lang);
    }

    // =========================================================
    // FIND ALL ORDERS
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public List<OrderBean> findAllOrders(String lang) {
        validateLanguage(lang);

        List<Order> orders =
                orderRepository.findAllOrderByNewest();

        return transformOrders(orders, lang);
    }

    // =========================================================
    // COUNTS
    // =========================================================

    @Override
    @Transactional(readOnly = true)
    public Long countOrders() {
        return orderRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Long countOrdersByConsumer(Integer consumerId) {
        validateId(consumerId, "Consumer ID");

        Consumer consumer = consumerRepository.findById(consumerId);

        if (consumer == null) {
            throw new ResourceNotFoundException(
                    "Consumer not found: " + consumerId
            );
        }

        return orderRepository.countByConsumerId(consumerId);
    }

    @Override
    @Transactional(readOnly = true)
    public Long countOrdersByBranch(
            Integer branchId,
            Integer providerId
    ) {
        validateId(branchId, "Branch ID");
        validateId(providerId, "Provider ID");

        Branch branch = getOwnedBranch(branchId, providerId);

        return orderRepository.countByBranchId(branch.getId());
    }

    @Override
    @Transactional(readOnly = true)
    public Long countOrdersByStatus(String status) {
        String normalizedStatus = normalizeStatus(status);

        return orderRepository.countByStatus(normalizedStatus);
    }

    // =========================================================
    // HELPER METHODS
    // =========================================================

    private Order getOrderById(Integer orderId) {

        Order order = orderRepository.findById(orderId);

        if (order == null) {
            throw new ResourceNotFoundException(
                    "Order not found: " + orderId
            );
        }

        return order;
    }

    private Branch getOwnedBranch(
            Integer branchId,
            Integer providerId
    ) {
        Branch branch = branchRepository.findById(branchId);

        if (branch == null) {
            throw new ResourceNotFoundException(
                    "Branch not found: " + branchId
            );
        }

        if (branch.getProvider() == null
                || !providerId.equals(branch.getProvider().getId())) {
            throw new ValidationException(
                    "This branch does not belong to this provider"
            );
        }

        return branch;
    }

    private void validateProviderOwnership(
            Order order,
            Integer providerId
    ) {
        if (order.getBranch() == null
                || order.getBranch().getProvider() == null
                || !providerId.equals(
                order.getBranch().getProvider().getId()
        )) {
            throw new ValidationException(
                    "This order does not belong to this provider"
            );
        }
    }

    private List<OrderBean> transformOrders(
            List<Order> orders,
            String lang
    ) {
        List<OrderBean> beans = new ArrayList<>();

        if (orders == null) {
            return beans;
        }

        for (Order order : orders) {
            OrderBean bean =
                    orderTransformer.transformFromEntityToBean(
                            order,
                            lang
                    );

            if (bean != null) {
                beans.add(bean);
            }
        }

        return beans;
    }

    private void validateOrderInput(
            OrderBean orderBean,
            Integer consumerId,
            String lang
    ) {
        if (orderBean == null) {
            throw new ValidationException(
                    "Order data is required"
            );
        }

        validateId(consumerId, "Consumer ID");
        validateId(orderBean.getBranchId(), "Branch ID");
        validateId(orderBean.getAreaId(), "Area ID");
        validateId(
                orderBean.getConsumerAddressId(),
                "Consumer address ID"
        );
        validateLanguage(lang);

        if (orderBean.getItems() == null
                || orderBean.getItems().isEmpty()) {
            throw new ValidationException(
                    "Order must contain at least one item"
            );
        }
    }

    private void validateId(Integer id, String fieldName) {
        if (id == null || id <= 0) {
            throw new ValidationException(
                    fieldName + " must be a positive number"
            );
        }
    }

    private void validateLanguage(String lang) {
        if (!"ar".equals(lang) && !"en".equals(lang)) {
            throw new ValidationException(
                    "Unsupported language: " + lang
            );
        }
    }

    private String normalizeStatus(String status) {

        if (status == null || status.trim().isEmpty()) {
            throw new ValidationException(
                    "Order status is required"
            );
        }

        String normalized = status.trim().toUpperCase(Locale.ROOT);

        if (!isKnownStatus(normalized)) {
            throw new ValidationException(
                    "Unknown order status: " + status
            );
        }

        return normalized;
    }

    private boolean isKnownStatus(String status) {
        return PENDING.equals(status)
                || CONFIRMED.equals(status)
                || PREPARING.equals(status)
                || OUT_FOR_DELIVERY.equals(status)
                || DELIVERED.equals(status)
                || CANCELLED.equals(status);
    }

    private void validateStatusTransition(
            String currentStatus,
            String newStatus
    ) {
        if (currentStatus == null) {
            throw new ValidationException(
                    "Current order status is missing"
            );
        }

        boolean allowed =
                (PENDING.equals(currentStatus)
                        && (CONFIRMED.equals(newStatus)
                        || CANCELLED.equals(newStatus)))

                        || (CONFIRMED.equals(currentStatus)
                        && (PREPARING.equals(newStatus)
                        || CANCELLED.equals(newStatus)))

                        || (PREPARING.equals(currentStatus)
                        && OUT_FOR_DELIVERY.equals(newStatus))

                        || (OUT_FOR_DELIVERY.equals(currentStatus)
                        && DELIVERED.equals(newStatus));

        if (!allowed) {
            throw new ValidationException(
                    "Cannot change order status from "
                            + currentStatus + " to " + newStatus
            );
        }
    }
}