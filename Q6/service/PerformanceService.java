package com.example.Q6.service;

import com.example.Q6.entity.Performance;

import java.util.List;

public interface PerformanceService {
    public Performance savePerformance(Performance performance);
    public List<Performance> getAll();
    public Performance getById(Long id);
    public Performance updatePerformance(Long id,Performance performance);
    public void deletePerformance(Long id);
}
