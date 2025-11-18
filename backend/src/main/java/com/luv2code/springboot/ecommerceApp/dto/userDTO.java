package com.luv2code.springboot.ecommerceApp.dto;

import lombok.Data;

@Data
public class userDTO {
    private String id;
    private String name;
    private String email;
    private String password;
    private String shippingAddress;
    private String paymentDetails;
}
