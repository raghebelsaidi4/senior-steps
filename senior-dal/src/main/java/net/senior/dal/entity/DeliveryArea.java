package net.senior.dal.entity;

public class DeliveryArea {

    private Integer id;
    private Float deliveryFees;
    private Integer deliverInMinutes;
    private Branch branch;
    private Area area;

    public DeliveryArea() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Float getDeliveryFees() {
        return deliveryFees;
    }

    public void setDeliveryFees(Float deliveryFees) {
        this.deliveryFees = deliveryFees;
    }

    public Integer getDeliverInMinutes() {
        return deliverInMinutes;
    }

    public void setDeliverInMinutes(Integer deliverInMinutes) {
        this.deliverInMinutes = deliverInMinutes;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }
}