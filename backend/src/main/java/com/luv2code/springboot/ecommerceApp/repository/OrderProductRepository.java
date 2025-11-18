package com.luv2code.springboot.ecommerceApp.repository;

import com.luv2code.springboot.ecommerceApp.entity.OrderProduct;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderProductRepository extends JpaRepository<OrderProduct, Long> {}
