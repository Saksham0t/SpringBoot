package com.luv2code.springboot.ecommerceApp.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.List;

@Entity@Data
public class User {
    @Id
    private String id;
    private String name;
    private String email;
    private String password;
    private String shippingAddress;
    private String paymentDetails;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Order> orders;
}

