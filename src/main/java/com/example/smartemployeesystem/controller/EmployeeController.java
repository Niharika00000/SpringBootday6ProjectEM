package com.example.smartemployeesystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.smartemployeesystem.entity.Employee;
import com.example.smartemployeesystem.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employee")
@Validated
public class EmployeeController {

    @Autowired
    private EmployeeService service;


    // CREATE EMPLOYEE

    @PostMapping
    public Employee createEmployee(
            @Valid @RequestBody Employee employee) {

        return service.saveEmployee(employee);
    }


    // DISPLAY ALL EMPLOYEES

    @GetMapping
    public List<Employee> getAllEmployees() {

        return service.getAllEmployees();
    }


    // RAISE SALARY

    @PutMapping("/raise/{id}/{percentage}")
    public Employee raiseSalary(
            @PathVariable Long id,

            @PathVariable Double percentage) {

        return service.raiseSalary(id, percentage);
    }
}