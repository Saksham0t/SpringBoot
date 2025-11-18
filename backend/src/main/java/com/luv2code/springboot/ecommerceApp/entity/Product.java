package com.luv2code.springboot.ecommerceApp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Product {
    @Id
    private String id;
    private String name;
    private int Price;
    private String Category;
    private String Description;
    private String ImageURL;
}

