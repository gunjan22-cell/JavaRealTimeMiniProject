package com.excelr.reports.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")   // This maps the browser "/" to the JSP
    public String home() {
        return "index";  // Spring will look for index.jsp in /WEB-INF/pages/
    }
}
