package com.learning.firstSpringBoot.controller;

import com.learning.firstSpringBoot.DAO.userDAO;
import com.learning.firstSpringBoot.entity.UserData;
import com.learning.firstSpringBoot.repository.UserRepository;
import com.learning.firstSpringBoot.uitils.ResponseStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v0/user")
public class userController {

    @Autowired
    UserRepository userRepository;

//    @GetMapping
//    public ResponseEntity<String> getUser(@RequestParam(value="name", required = false) String name, @RequestHeader("gender") String uname){
////        ResponseStructure res = new ResponseStructure();
////        res.setMessage("User Retrived Successfullu");
////        res.getDetails(uname);
//
//        return ResponseEntity.accepted().body("Getting all users");
//    }


private final userDAO userDAO;

    public userController(userDAO userDAO) {
        this.userDAO = userDAO;
    }

    @GetMapping
    public ResponseEntity<List<UserData>> getAllUsers() {
        return ResponseEntity.ok(userDAO.getAllUsers());
    }

    @GetMapping("/dep/{dep}")
    public ResponseEntity<List<UserData>> getByDepartment(@PathVariable String dep) {
        return ResponseEntity.ok(userDAO.getUsersByDepartment(dep));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<UserData> getByName(@PathVariable String name) {
        return ResponseEntity.ok(userDAO.getUserByName(name));
    }




//
//
//    @GetMapping
//    public ResponseEntity<List<UserData>> getUser(){
//        return ResponseEntity.accepted().body(userRepository.findAll());
//    }
//
//    @GetMapping("/{Id}")
//    public Long getUserById(@RequestHeader("gender") String na, @PathVariable Long Id){
//        return Id;
//    }
//
//    @PostMapping
//    public ResponseEntity<UserData> addUser(@RequestBody UserData user){
//        ResponseStructure res = new ResponseStructure();
//        res.setMessage("User Retrived Successfullu");
//        res.setDetails(user);
//
//        return ResponseEntity.accepted().body(userRepository.save(user));
//    }

    @PutMapping
    public void updateUser(){
        System.out.println("Update User");
    }

    @DeleteMapping
    public void deleteUser(){
        System.out.println("Delete User");
    }

}
