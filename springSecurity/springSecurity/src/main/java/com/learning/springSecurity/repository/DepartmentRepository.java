package com.learning.springSecurity.repository;

import com.learning.springSecurity.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
