package com.learning.firstSpringBoot.DAO;

import com.learning.firstSpringBoot.entity.UserData;
import com.learning.firstSpringBoot.repository.UserRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class userDAO {

    private final UserRepository userRepository;

    public userDAO(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserData> getAllUsers() {
        return userRepository.findAll();
    }

    public UserData getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public UserData saveUser(UserData user) {
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // Use the @Query methods from repository
    public List<UserData> getUsersByDepartment(String dep) {
        return userRepository.findByDepartment(dep);
    }

    public UserData getUserByName(String name) {
        return userRepository.findByName(name);
    }
}
