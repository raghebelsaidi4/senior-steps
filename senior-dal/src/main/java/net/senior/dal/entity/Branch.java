package net.senior.dal.entity;

import java.math.BigDecimal;
import java.sql.Time;
import java.util.HashSet;
import java.util.Set;

public class Branch {

    private Integer id;
    private String nameAr;
    private String nameEn;
    private String phone;
    private BigDecimal lat;
    private BigDecimal lng;
    private Time openAt;
    private Time closeAt;
    private Set<DeliveryArea> deliveryAreas = new HashSet<>();
    private Set<ProviderUser> providerUsers = new HashSet<>();
    private Set<Order> orders = new HashSet<>();
    private Area area;
    private Provider provider;

    public Branch() {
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public BigDecimal getLat() {
        return lat;
    }

    public void setLat(BigDecimal lat) {
        this.lat = lat;
    }

    public BigDecimal getLng() {
        return lng;
    }

    public void setLng(BigDecimal lng) {
        this.lng = lng;
    }

    public Time getOpenAt() {
        return openAt;
    }

    public void setOpenAt(Time openAt) {
        this.openAt = openAt;
    }

    public Time getCloseAt() {
        return closeAt;
    }

    public void setCloseAt(Time closeAt) {
        this.closeAt = closeAt;
    }

    public Set<DeliveryArea> getDeliveryAreas() {
        return deliveryAreas;
    }

    public void setDeliveryAreas(Set<DeliveryArea> deliveryAreas) {
        this.deliveryAreas = deliveryAreas;
    }

    public Set<ProviderUser> getProviderUsers() {
        return providerUsers;
    }

    public void setProviderUsers(Set<ProviderUser> providerUsers) {
        this.providerUsers = providerUsers;
    }

    public Set<Order> getOrders() {
        return orders;
    }

    public void setOrders(Set<Order> orders) {
        this.orders = orders;
    }

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }

    public Provider getProvider() {
        return provider;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }
}