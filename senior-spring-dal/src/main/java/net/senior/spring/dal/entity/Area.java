package net.senior.spring.dal.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(
        name = "area",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_area_name_ar_city",
                        columnNames = {"name_ar", "city_id"}
                ),
                @UniqueConstraint(
                        name = "uk_area_name_en_city",
                        columnNames = {"name_en", "city_id"}
                )
        }
)
public class Area {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name_ar", nullable = false, length = 255)
    private String nameAr;

    @Column(name = "name_en", nullable = false, length = 255)
    private String nameEn;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

    @OneToMany(mappedBy = "area", fetch = FetchType.LAZY)
    private Set<Branch> branches = new HashSet<>();

    @OneToMany(mappedBy = "area", fetch = FetchType.LAZY)
    private Set<DeliveryArea> deliveryAreas = new HashSet<>();

    @OneToMany(mappedBy = "area", fetch = FetchType.LAZY)
    private Set<Order> orders = new HashSet<>();

    public Area() {
    }

    public Area(City city, String nameAr, String nameEn) {
        this.city = city;
        this.nameAr = nameAr;
        this.nameEn = nameEn;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNameAr() {
        return nameAr;
    }

    public void setNameAr(String nameAr) {
        this.nameAr = nameAr;
    }

    public String getNameEn() {
        return nameEn;
    }

    public void setNameEn(String nameEn) {
        this.nameEn = nameEn;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public Set<Branch> getBranches() {
        return branches;
    }

    public void setBranches(Set<Branch> branches) {
        this.branches = branches;
    }

    public Set<DeliveryArea> getDeliveryAreas() {
        return deliveryAreas;
    }

    public void setDeliveryAreas(Set<DeliveryArea> deliveryAreas) {
        this.deliveryAreas = deliveryAreas;
    }

    public Set<Order> getOrders() {
        return orders;
    }

    public void setOrders(Set<Order> orders) {
        this.orders = orders;
    }
}
