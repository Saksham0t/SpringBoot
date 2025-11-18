package com.luv2code.springboot.ecommerceApp.dto;

import lombok.Data;

@Data
public class OrderProductDTO {
    private String productid;
    private int quantity;
}
