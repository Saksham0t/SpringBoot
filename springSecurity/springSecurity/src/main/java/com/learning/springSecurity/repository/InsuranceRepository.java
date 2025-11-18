package com.learning.springSecurity.repository;

import com.learning.springSecurity.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}