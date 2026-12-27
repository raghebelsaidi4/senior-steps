package net.senior.spring.bl.transformer;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import net.senior.common.bean.OrderBean;
import net.senior.common.bean.OrderItemBean;
import net.senior.spring.dal.entity.Order;
import net.senior.spring.dal.entity.OrderItem;

import java.util.ArrayList;
import java.util.List;

@Component
public class OrderTransformer
        implements CommonTransformer<Order, OrderBean> {

    private final OrderItemTransformer orderItemTransformer;

    @Autowired
    public OrderTransformer(
            OrderItemTransformer orderItemTransformer
    ) {
        this.orderItemTransformer = orderItemTransformer;
    }

    @Override
    public OrderBean transformFromEntityToBean(
            Order entity,
            String lang
    ) {
        if (entity == null) {
            return null;
        }

        OrderBean bean = new OrderBean();

        bean.setId(entity.getId());
        bean.setOrderAt(entity.getOrderAt());
        bean.setDeliveryFees(entity.getDeliveryFees());
        bean.setStatus(entity.getStatus());

        if (entity.getConsumer() != null) {
            bean.setConsumerId(entity.getConsumer().getId());
        }

        if (entity.getBranch() != null) {
            bean.setBranchId(entity.getBranch().getId());
        }

        if (entity.getArea() != null) {
            bean.setAreaId(entity.getArea().getId());
        }

        if (entity.getConsumerAddress() != null) {
            bean.setConsumerAddressId(
                    entity.getConsumerAddress().getId()
            );
        }

        List<OrderItemBean> itemBeans = new ArrayList<>();
        float itemsTotal = 0f;

        if (entity.getItems() != null) {
            for (OrderItem item : entity.getItems()) {

                OrderItemBean itemBean =
                        orderItemTransformer
                                .transformFromEntityToBean(item, lang);

                if (itemBean != null) {
                    itemBeans.add(itemBean);

                    if (itemBean.getSubtotal() != null) {
                        itemsTotal += itemBean.getSubtotal();
                    }
                }
            }
        }

        bean.setItems(itemBeans);
        bean.setItemsTotal(itemsTotal);

        float deliveryFees = entity.getDeliveryFees() != null
                ? entity.getDeliveryFees()
                : 0f;

        bean.setGrandTotal(itemsTotal + deliveryFees);

        return bean;
    }

    @Override
    public Order transformFromBeanToEntity(OrderBean bean) {
        if (bean == null) {
            return null;
        }

        Order entity = new Order();

        // Relationships, orderAt, status and deliveryFees
        // are assigned and validated by OrderManager.

        return entity;
    }
}