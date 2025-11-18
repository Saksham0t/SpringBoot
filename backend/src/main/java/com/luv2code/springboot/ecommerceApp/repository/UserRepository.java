package com.luv2code.springboot.ecommerceApp.repository;

import com.luv2code.springboot.ecommerceApp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {}
