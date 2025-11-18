package com.learning.PgFinder.repository;

import com.learning.PgFinder.entity.Pg;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PgRepository extends JpaRepository<Pg, Long> {
}
