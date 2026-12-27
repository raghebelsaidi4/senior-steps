
package net.senior.common.bean;

public class DeliveryAreaBean {

    private Integer id;

    private Float deliveryFees;

    private Integer deliverInMinutes;

    private Integer branchId;

    private String branchName;

    private Integer areaId;

    private String areaName;

    public DeliveryAreaBean() {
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

    public Integer getBranchId() {
        return branchId;
    }

    public void setBranchId(Integer branchId) {
        this.branchId = branchId;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public Integer getAreaId() {
        return areaId;
    }

    public void setAreaId(Integer areaId) {
        this.areaId = areaId;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }
}
