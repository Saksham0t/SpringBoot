package com.learning.EventManagement.controller;

import com.learning.EventManagement.entity.User;
import com.learning.EventManagement.repository.UserRepository;
import com.learning.EventManagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v0/user")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

//    @GetMapping
//    public ResponseEntity<List<User>> getAllUsers(){
//        return ResponseEntity.accepted().body(userRepository.findAll());
//    }
//
//    @GetMapping("/{Id}")
//    public Long getuserById(@PathVariable Long Id){
//        return Id;
//    }
//
//    @PostMapping
//    public ResponseEntity<User> addUser(@RequestBody User user){
//        return ResponseEntity.accepted().body(userRepository.save(user));
//    }

    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }
}
