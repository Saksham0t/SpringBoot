package com.luv2code.springboot.ecommerceApp.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class orderDTO {
    private String id;
    private String userId;
    private List<OrderProductDTO> products;
    private int totalPrice;
    private LocalDate orderDate;
    private String shippingAddress;
    private String orderStatus;
    private String paymentStatus;
    private String paymentMethod;
}
