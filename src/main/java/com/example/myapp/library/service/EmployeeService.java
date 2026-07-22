package com.example.myapp.library.service;

import com.example.myapp.library.model.Employee;
import com.example.myapp.library.repository.EmployeeRepository;

import java.util.List;

public class EmployeeService {
    private final EmployeeRepository employeeRepository = new EmployeeRepository();

    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
}
