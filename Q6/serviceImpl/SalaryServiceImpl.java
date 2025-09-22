package com.example.Q6.serviceImpl;

import com.example.Q6.entity.Attendance;
import com.example.Q6.entity.Salary;
import com.example.Q6.exception.InvalidInputDException;
import com.example.Q6.exception.RequiredFieldException;
import com.example.Q6.repository.SalaryRepository;
import com.example.Q6.service.SalaryService;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SalaryServiceImpl implements SalaryService {
    private static final Logger logger= LoggerFactory.getLogger(SalaryServiceImpl.class);

    @Autowired
    SalaryRepository salaryRepository;

    @Override
    public Salary SalarySave(Salary salary)
    {
        logger.info("save method started");
        if(salary.getName()==null){
            logger.warn("name can not be null");
            throw  new RequiredFieldException("Field may not be null");
        }
        if(salary.getName().isEmpty()){
            logger.warn("name can not be empty");
            throw  new InvalidInputDException("Fields cant be empty");
        }
        return salaryRepository.save(salary);
    }
    @Override
    public List<Salary> getAll(){
        logger.info("get all started");
        return salaryRepository.findAll();
    }
   @Override
    public Optional<Salary> getById(Long id){
       logger.info("get by id method started");
        return salaryRepository.findById(id);
    }
    @Override
    @Transactional
    public Salary updateSalary(Long id,Salary updateSalary){
        logger.info("get update method started");
        Salary sal=salaryRepository.findById(id).orElseThrow(()-> new RuntimeException("id not found"));
        sal.setName(updateSalary.getName());
        sal.setSalary(updateSalary.getSalary());
        sal.setDate(updateSalary.getDate());

        return sal;
    }
    @Override
    public void deleteSalary(Long id){
        logger.info("delete method started");
        Salary sal1=salaryRepository.getById(id);
        salaryRepository.delete(sal1);
    }
}
