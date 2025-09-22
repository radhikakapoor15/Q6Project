package com.example.Q6.service;

import com.example.Q6.entity.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    public Employee EmployeeSave(Employee employee);
public List<Employee> getAll();
public Optional<Employee> getById(Long id);
public Employee updateEmployee(Long id,Employee updateEmployee);
public void deleteEmployee(Long id);
}
