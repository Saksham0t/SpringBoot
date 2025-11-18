package com.luv2code.springboot.ecommerceApp.service;

import com.luv2code.springboot.ecommerceApp.repository.UserRepository;
import com.luv2code.springboot.ecommerceApp.dto.userDTO;
import com.luv2code.springboot.ecommerceApp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // GET: Fetch all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // GET: Fetch user by ID
    public User getUserById(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
    }

    // POST: Create a new user
    public User createUser(User user) {
        if (userRepository.existsById(user.getId())) {
            throw new RuntimeException("User with ID already exists: " + user.getId());
        }
        return userRepository.save(user);
    }

    // PUT: Update an existing user
    public User updateUser(String id, User updatedUser) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));

        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setPassword(updatedUser.getPassword());
        existingUser.setShippingAddress(updatedUser.getShippingAddress());
        existingUser.setPaymentDetails(updatedUser.getPaymentDetails());

        return userRepository.save(existingUser);
    }

    // DELETE: Remove a user by ID
    public void deleteUser(String id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with ID: " + id);
        }
        userRepository.deleteById(id);
    }
    public userDTO toDTO(User user) {
        if (user == null) return null;

        userDTO dto = new userDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setPassword(user.getPassword());
        dto.setEmail(user.getEmail());
        dto.setShippingAddress(user.getShippingAddress());
        dto.setPaymentDetails(user.getPaymentDetails());
        return dto;
    }

    public static User toEntity(userDTO dto) {
        if (dto == null) return null;

        User user = new User();
        user.setId(dto.getId());
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setShippingAddress(dto.getShippingAddress());
        user.setPaymentDetails(dto.getPaymentDetails());
        return user;
    }
}

