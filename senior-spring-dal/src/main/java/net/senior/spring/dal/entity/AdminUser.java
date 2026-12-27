package net.senior.spring.dal.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "admin_user", uniqueConstraints = {@UniqueConstraint(columnNames = "username")})
public class AdminUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "username", nullable = true, length = 45)
    private String username;

    @Column(name = "password", nullable = true, length = 255)
    private String password;

    @Column(name = "active", nullable = true)
    private Boolean active;

    public AdminUser() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}