package net.senior.common.bean;

public class CityBean {

    private String nameAr;
    private String nameEn;
    private String name;

    public CityBean() {
    }

    public CityBean(String nameAr, String nameEn, String name) {
        this.nameAr = nameAr;
        this.nameEn = nameEn;
        this.name = name;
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
}
