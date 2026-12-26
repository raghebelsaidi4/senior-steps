package net.senior.dal.entity;

import java.util.HashSet;
import java.util.Set;

public class City {

    private Integer id;
    private String nameAr;
    private String nameEn;
    private Set<Area> areas = new HashSet<>();
    private Set<ConsumerAddress> consumerAddresses = new HashSet<>();

    public City() {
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

    public Set<Area> getAreas() {
        return areas;
    }

    public void setAreas(Set<Area> areas) {
        this.areas = areas;
    }

    public Set<ConsumerAddress> getConsumerAddresses() {
        return consumerAddresses;
    }

    public void setConsumerAddresses(Set<ConsumerAddress> consumerAddresses) {
        this.consumerAddresses = consumerAddresses;
    }
}