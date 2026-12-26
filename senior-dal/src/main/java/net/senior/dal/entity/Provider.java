package net.senior.dal.entity;

import java.util.HashSet;
import java.util.Set;

public class Provider {

    private Integer id;
    private String nameAr;
    private String nameEn;
    private String hotline;
    private String logoPathAr;
    private String logoPathEn;
    private Set<Branch> branches = new HashSet<>();
    private Set<Category> categories = new HashSet<>();
    private Set<ProviderUser> providerUsers = new HashSet<>();

    public Provider() {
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

    public String getHotline() {
        return hotline;
    }

    public void setHotline(String hotline) {
        this.hotline = hotline;
    }

    public String getLogoPathAr() {
        return logoPathAr;
    }

    public void setLogoPathAr(String logoPathAr) {
        this.logoPathAr = logoPathAr;
    }

    public String getLogoPathEn() {
        return logoPathEn;
    }

    public void setLogoPathEn(String logoPathEn) {
        this.logoPathEn = logoPathEn;
    }

    public Set<Branch> getBranches() {
        return branches;
    }

    public void setBranches(Set<Branch> branches) {
        this.branches = branches;
    }

    public Set<Category> getCategories() {
        return categories;
    }

    public void setCategories(Set<Category> categories) {
        this.categories = categories;
    }

    public Set<ProviderUser> getProviderUsers() {
        return providerUsers;
    }

    public void setProviderUsers(Set<ProviderUser> providerUsers) {
        this.providerUsers = providerUsers;
    }
}