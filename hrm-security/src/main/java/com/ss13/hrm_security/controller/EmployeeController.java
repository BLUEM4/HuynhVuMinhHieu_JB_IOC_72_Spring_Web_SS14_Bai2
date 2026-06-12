package com.ss13.hrm_security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @GetMapping
    public List<Map<String, Object>> getAllEmployees() {
        List<Map<String, Object>> employees = new ArrayList<>();

        Map<String, Object> emp1 = new HashMap<>();
        emp1.put("id", 1);
        emp1.put("fullName", "Nguyễn Công Nam");
        emp1.put("salary", 5000.0);

        Map<String, Object> emp2 = new HashMap<>();
        emp2.put("id", 2);
        emp2.put("fullName", "Phạm Tuấn Khoa");
        emp2.put("salary", 5000.0);

        employees.add(emp1);
        employees.add(emp2);

        return employees;
    }
}