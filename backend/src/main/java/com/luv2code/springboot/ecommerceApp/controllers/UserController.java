package com.luv2code.springboot.ecommerceApp.controllers;

import com.luv2code.springboot.ecommerceApp.dto.userDTO;
import com.luv2code.springboot.ecommerceApp.entity.User;
import com.luv2code.springboot.ecommerceApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<userDTO> getAll() {
        return userService.getAllUsers()
                .stream()
                .map(userService::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<userDTO> getById(@PathVariable String id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(userService.toDTO(user));
    }

    @PostMapping
    public ResponseEntity<userDTO> create(@RequestBody userDTO userDTO) {
        User user = UserService.toEntity(userDTO);
        User savedUser = userService.createUser(user);
        return ResponseEntity.ok(userService.toDTO(savedUser));
    }

    @PutMapping("/{id}")
    public ResponseEntity<userDTO> update(@PathVariable String id, @RequestBody userDTO userDTO) {
        User updatedUser = userService.updateUser(id, UserService.toEntity(userDTO));
        return ResponseEntity.ok(userService.toDTO(updatedUser));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        userService.deleteUser(id);
        return ResponseEntity.ok().build();
    }
}
