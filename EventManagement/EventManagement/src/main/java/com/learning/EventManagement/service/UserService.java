package com.learning.EventManagement.service;

import com.learning.EventManagement.entity.User;
import com.learning.EventManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers(){

        logger.warn("getAllUsers() method called");

        List<User> users = userRepository.findAll();
        logger.info("Number of users found: {}", users.size());

        return users;
    }
}

