package net.senior.spring.dal.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "delivery_area")
public class DeliveryArea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "delivery_fees", nullable = true)
    private Float deliveryFees;

    @Column(name = "deliver_in_minutes", nullable = true)
    private Integer deliverInMinutes;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "branch_id", nullable = true)
    private Branch branch;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "area_id", nullable = true)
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