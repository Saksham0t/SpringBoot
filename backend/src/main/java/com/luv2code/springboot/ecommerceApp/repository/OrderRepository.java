package com.luv2code.springboot.ecommerceApp.repository;

import com.luv2code.springboot.ecommerceApp.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {}
