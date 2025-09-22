package com.example.Q6.service;

import com.example.Q6.entity.Salary;

import java.util.List;
import java.util.Optional;

public interface SalaryService {
    public Salary SalarySave(Salary salary);
    public List<Salary> getAll();
    public Optional<Salary> getById(Long id);
    public Salary updateSalary(Long id,Salary salary);
    public void deleteSalary(Long id);
}
