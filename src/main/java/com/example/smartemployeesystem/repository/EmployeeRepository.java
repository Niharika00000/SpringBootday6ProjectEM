package com.example.smartemployeesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smartemployeesystem.entity.Employee;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

}