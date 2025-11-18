package com.learning.firstSpringBoot.repository;

import com.learning.firstSpringBoot.entity.UserData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<UserData, Long> {

    @Query("SELECT u FROM UserData u WHERE u.dep = ?1")
    List<UserData> findByDepartment(String dep);

    @Query("SELECT u FROM UserData u WHERE u.name = ?1")
    UserData findByName(String name);
}
