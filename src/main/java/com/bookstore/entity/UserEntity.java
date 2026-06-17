package com.bookstore.entity;

import java.util.List;

import jakarta.persistence.*;
import jakarta.persistence.OneToMany;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "User_Details")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "User_Name")
    private String name;

    @Column(name = "User_Email")
    private String email;

    @Column(name = "User_password")
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "User_role")
    private Role role;
    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<OrderEntity> orders;

    public UserEntity() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
    public List<OrderEntity> getOrders() {
        return orders;
    }

    public void setOrders(
            List<OrderEntity> orders) {
        this.orders = orders;
    }

}