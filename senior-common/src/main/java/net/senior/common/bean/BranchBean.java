package net.senior.common.bean;

import java.math.BigDecimal;
import java.sql.Time;

public class BranchBean {

    private Integer id;

    private String nameAr;
    private String nameEn;
    private String name;

    private String phone;

    private BigDecimal lat;
    private BigDecimal lng;

    private Time openAt;
    private Time closeAt;

    private Integer areaId;
    private String areaName;

    private Integer providerId;

    public BranchBean() {
    }

    // Getters and Setters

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public Integer getProviderId() {
        return providerId;
    }

    public void setProviderId(Integer providerId) {
        this.providerId = providerId;
    }
}