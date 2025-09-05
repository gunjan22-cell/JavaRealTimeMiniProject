package com.excelr.reports.repository;

import com.excelr.reports.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    // Add this method to check if a user exists by email
    boolean existsByEmail(String email);
}
