package com.luv2code.springboot.ecommerceApp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class CartItem {
    @Id
    private String id;

    private String productid;

    private int quantity;
    private int totalPrice;
}

