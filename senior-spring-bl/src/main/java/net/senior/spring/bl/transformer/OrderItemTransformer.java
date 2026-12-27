package net.senior.spring.bl.transformer;

import org.springframework.stereotype.Component;

import net.senior.common.bean.OrderItemBean;
import net.senior.spring.dal.entity.OrderItem;

@Component
public class OrderItemTransformer
        implements CommonTransformer<OrderItem, OrderItemBean> {

    @Override
    public OrderItemBean transformFromEntityToBean(
            OrderItem entity,
            String lang
    ) {
        if (entity == null) {
            return null;
        }

        OrderItemBean bean = new OrderItemBean();

        bean.setId(entity.getId());
        bean.setQuantity(entity.getQuantity());
        bean.setPrice(entity.getPrice());

        if (entity.getProduct() != null) {
            bean.setProductId(entity.getProduct().getId());

            if ("ar".equals(lang)) {
                bean.setProductName(entity.getProduct().getNameAr());
            } else {
                bean.setProductName(entity.getProduct().getNameEn());
            }
        }

        if (entity.getQuantity() != null && entity.getPrice() != null) {
            bean.setSubtotal(
                    entity.getQuantity() * entity.getPrice()
            );
        }

        return bean;
    }

    @Override
    public OrderItem transformFromBeanToEntity(OrderItemBean bean) {
        if (bean == null) {
            return null;
        }

        OrderItem entity = new OrderItem();

        entity.setQuantity(bean.getQuantity());

        // Product, Order and price are assigned by OrderManager.
        return entity;
    }
}