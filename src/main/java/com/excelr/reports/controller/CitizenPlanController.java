package com.excelr.reports.controller;

import com.excelr.reports.entity.CitizenPlan;
import com.excelr.reports.service.CitizenPlanService;
import com.excelr.reports.util.ExcelGenerator;
import com.excelr.reports.util.PdfGenerator;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;
import java.util.List;

@Controller
public class CitizenPlanController {

    private final CitizenPlanService service;

    public CitizenPlanController(CitizenPlanService service) {
        this.service = service;
    }

    // Display plans page (index.jsp)
    @GetMapping("/plans")
    public String getPlans(Model model) {
        List<CitizenPlan> plans = service.getAllCitizenPlans();  // use getAllCitizenPlans()
        model.addAttribute("plans", plans);
        return "index";  // maps to index.jsp
    }

    // Display citizenPlans page (citizenPlans.jsp)
    @GetMapping("/citizen-plans")
    public String showCitizenPlans(Model model) {
        List<CitizenPlan> plans = service.getAllCitizenPlans(); // fetch from DB
        model.addAttribute("plans", plans); // send to JSP
        return "citizenPlans"; // maps to citizenPlans.jsp
    }

    // Download Plans Excel from /plans
    @GetMapping("/plans/download/excel")
    public void downloadPlansExcel(HttpServletResponse response) throws IOException {
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=plans.xlsx");

        List<CitizenPlan> plans = service.getAllCitizenPlans();
        ExcelGenerator<CitizenPlan> generator = new ExcelGenerator<>(plans, CitizenPlan.class);
        generator.generateExcel(response);
    }

    // Download Plans PDF from /plans
    @GetMapping("/plans/download/pdf")
    public void downloadPlansPdf(HttpServletResponse response) {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=plans.pdf");

        List<CitizenPlan> plans = service.getAllCitizenPlans();
        PdfGenerator<CitizenPlan> generator = new PdfGenerator<>(plans, CitizenPlan.class);
        generator.generatePdf(response);
    }

    // Optional: Add Excel download specifically for /citizen-plans
    @GetMapping("/citizen-plans/download/excel")
    public void downloadCitizenPlansExcel(HttpServletResponse response) throws IOException {
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=citizen_plans.xlsx");

        List<CitizenPlan> plans = service.getAllCitizenPlans();
        ExcelGenerator<CitizenPlan> generator = new ExcelGenerator<>(plans, CitizenPlan.class);
        generator.generateExcel(response);
    }

    // Optional: Add PDF download specifically for /citizen-plans
    @GetMapping("/citizen-plans/download/pdf")
    public void downloadCitizenPlansPdf(HttpServletResponse response) {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=citizen_plans.pdf");

        List<CitizenPlan> plans = service.getAllCitizenPlans();
        PdfGenerator<CitizenPlan> generator = new PdfGenerator<>(plans, CitizenPlan.class);
        generator.generatePdf(response);
    }
}
