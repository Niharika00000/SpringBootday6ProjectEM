package com.example.smartemployeesystem.service;

import java.util.List;

import com.example.smartemployeesystem.entity.Employee;

public interface EmployeeService {

    Employee saveEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Employee raiseSalary(Long id,
                         Double percentage);
}