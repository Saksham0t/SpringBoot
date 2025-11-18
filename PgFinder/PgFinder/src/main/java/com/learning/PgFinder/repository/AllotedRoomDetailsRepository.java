package com.learning.PgFinder.repository;

import com.learning.PgFinder.entity.AllotedRoomDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AllotedRoomDetailsRepository extends JpaRepository<AllotedRoomDetails, Long> {
}