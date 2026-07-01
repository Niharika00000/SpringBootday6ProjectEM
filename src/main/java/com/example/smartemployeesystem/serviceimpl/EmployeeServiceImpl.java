package com.example.smartemployeesystem.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.smartemployeesystem.entity.Employee;
import com.example.smartemployeesystem.exception.EmployeeNotFoundException;
import com.example.smartemployeesystem.exception.InvalidDesignationException;
import com.example.smartemployeesystem.repository.EmployeeRepository;
import com.example.smartemployeesystem.service.EmployeeService;

@Service
public class EmployeeServiceImpl
        implements EmployeeService {

    @Autowired
    private EmployeeRepository repository;


    @Override
    public Employee saveEmployee(Employee employee) {

        switch (employee.getDesignation()) {

            case "Prog":
                employee.setSalary(30000.0);
                break;

            case "Mang":
                employee.setSalary(50000.0);
                break;

            case "Test":
                employee.setSalary(25000.0);
                break;

            default:
                throw new InvalidDesignationException(
                        "Only Prog, Mang and Test are allowed");
        }

        return repository.save(employee);
    }


    @Override
    public List<Employee> getAllEmployees() {

        return repository.findAll();
    }


    @Override
    public Employee raiseSalary(Long id,
                                Double percentage) {

        if (percentage < 1 || percentage > 10) {

            throw new RuntimeException(
                    "Percentage must be between 1 and 10");
        }

        Employee employee =
                repository.findById(id)
                        .orElseThrow(() ->
                                new EmployeeNotFoundException(
                                        "Employee Not Found"));

        Double newSalary =
                employee.getSalary() +
                        (employee.getSalary()
                                * percentage / 100);

        employee.setSalary(newSalary);

        return repository.save(employee);
    }
}