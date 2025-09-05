package com.excelr.reports.repository;

import com.excelr.reports.entity.CitizenPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitizenPlanRepository extends JpaRepository<CitizenPlan, Long> {
    // JpaRepository provides methods like findAll(), save(), deleteById()
}
