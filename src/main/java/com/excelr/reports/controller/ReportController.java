package com.excelr.reports.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {

    @GetMapping("/report")
    public String showReportPage() {
        return "index"; // This tells Spring to look for index.jsp
    }
}
