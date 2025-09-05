package com.excelr.reports.service;

import com.excelr.reports.entity.CitizenPlan;
import com.excelr.reports.repository.CitizenPlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitizenPlanService {

    private final CitizenPlanRepository repo;

    public CitizenPlanService(CitizenPlanRepository repo) {
        this.repo = repo;
    }

    // Updated method name to match controller
    public List<CitizenPlan> getAllCitizenPlans() {
        return repo.findAll();
    }

    public CitizenPlan savePlan(CitizenPlan plan) {
        return repo.save(plan);
    }
}
