
package net.senior.common.bean;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class OrderBean {

    private Integer id;
    private Timestamp orderAt;
    private Float deliveryFees;
    private String status;

    private Integer consumerId;
    private Integer branchId;
    private Integer areaId;
    private Integer consumerAddressId;

    private List<OrderItemBean> items = new ArrayList<>();

    private Float itemsTotal;
    private Float grandTotal;

    public OrderBean() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Timestamp getOrderAt() {
        return orderAt;
    }

    public void setOrderAt(Timestamp orderAt) {
        this.orderAt = orderAt;
    }

    public Float getDeliveryFees() {
        return deliveryFees;
    }

    public void setDeliveryFees(Float deliveryFees) {
        this.deliveryFees = deliveryFees;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getConsumerId() {
        return consumerId;
    }

    public void setConsumerId(Integer consumerId) {
        this.consumerId = consumerId;
    }

    public Integer getBranchId() {
        return branchId;
    }

    public void setBranchId(Integer branchId) {
        this.branchId = branchId;
    }

    public Integer getAreaId() {
        return areaId;
    }

    public void setAreaId(Integer areaId) {
        this.areaId = areaId;
    }

    public Integer getConsumerAddressId() {
        return consumerAddressId;
    }

    public void setConsumerAddressId(Integer consumerAddressId) {
        this.consumerAddressId = consumerAddressId;
    }

    public List<OrderItemBean> getItems() {
        return items;
    }

    public void setItems(List<OrderItemBean> items) {
        this.items = items;
    }

    public Float getItemsTotal() {
        return itemsTotal;
    }

    public void setItemsTotal(Float itemsTotal) {
        this.itemsTotal = itemsTotal;
    }

    public Float getGrandTotal() {
        return grandTotal;
    }

    public void setGrandTotal(Float grandTotal) {
        this.grandTotal = grandTotal;
    }
}
