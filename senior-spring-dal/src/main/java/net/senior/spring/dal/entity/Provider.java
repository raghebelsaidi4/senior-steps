package net.senior.spring.dal.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(
        name = "provider",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "name_ar"),
                @UniqueConstraint(columnNames = "name_en"),
                @UniqueConstraint(columnNames = "hotline")
        }
)
public class Provider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name_ar", nullable = true, length = 255)
    private String nameAr;

    @Column(name = "name_en", nullable = true, length = 255)
    private String nameEn;

    @Column(name = "hotline", nullable = false, length = 20)
    private String hotline;

    @Column(name = "logo_path_ar", nullable = false, length = 255)
    private String logoPathAr;

    @Column(name = "logo_path_en", nullable = false, length = 255)
    private String logoPathEn;

    @OneToMany(mappedBy = "provider", fetch = FetchType.LAZY)
    private Set<Branch> branches = new HashSet<>();

    @OneToMany(mappedBy = "provider", fetch = FetchType.LAZY)
    private Set<Category> categories = new HashSet<>();

    @OneToMany(mappedBy = "provider", fetch = FetchType.LAZY)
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