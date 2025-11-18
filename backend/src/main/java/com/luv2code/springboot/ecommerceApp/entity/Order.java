package com.luv2code.springboot.ecommerceApp.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="orders")
@Data
public class Order {
    @Id
    private String id;


    @ManyToOne
    private User user;

    @OneToMany(cascade = CascadeType.ALL)
    private List<OrderProduct> products;

    private int totalPrice;
    private LocalDate orderDate;
    private String shippingAddress;
    private String orderStatus;
    private String paymentStatus;
    private String paymentMethod;
}

