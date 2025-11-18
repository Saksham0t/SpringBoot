package com.luv2code.springboot.ecommerceApp.repository;

import com.luv2code.springboot.ecommerceApp.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, String> {

    Optional<CartItem> findByProductid(String productid);
}
