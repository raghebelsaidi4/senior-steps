package net.senior.spring.dal.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "consumer", uniqueConstraints = {@UniqueConstraint(columnNames = "email"), @UniqueConstraint(columnNames = "phone")})
public class Consumer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "email", nullable = true, length = 100)
    private String email;

    @Column(name = "password", nullable = true, length = 255)
    private String password;

    @Column(name = "fullname", nullable = true, length = 100)
    private String fullname;

    @Column(name = "phone", nullable = true, length = 45)
    private String phone;

    @Column(name = "gender", nullable = false, length = 45)
    private String gender;

    @OneToMany(mappedBy = "consumer", fetch = FetchType.LAZY)
    private Set<ConsumerAddress> addresses = new HashSet<>();

    @OneToMany(mappedBy = "consumer", fetch = FetchType.LAZY)
    private Set<Order> orders = new HashSet<>();

    public Consumer() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Set<ConsumerAddress> getAddresses() {
        return addresses;
    }

    public void setAddresses(Set<ConsumerAddress> addresses) {
        this.addresses = addresses;
    }

    public Set<Order> getOrders() {
        return orders;
    }

    public void setOrders(Set<Order> orders) {
        this.orders = orders;
    }
}