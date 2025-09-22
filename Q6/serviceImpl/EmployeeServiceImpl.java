package com.example.Q6.serviceImpl;

import com.example.Q6.entity.Employee;
import com.example.Q6.exception.IdNotFoundException;
import com.example.Q6.exception.InvalidInputDException;
import com.example.Q6.exception.RequiredFieldException;
import com.example.Q6.repository.EmployeeRepository;
import com.example.Q6.service.EmployeeService;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private static final Logger logger= LoggerFactory.getLogger(EmployeeServiceImpl.class);
    @Autowired
    EmployeeRepository employeeRepository;

    @Override
    public Employee EmployeeSave(Employee employee) {
logger.info("saving employeee started");
        if(employee.getName()==null){
            logger.warn("name can not be null");
            throw  new RequiredFieldException("Field may not be null");
        }
        if(employee.getName().isEmpty()){
            logger.warn("name can not be empty");
            throw  new InvalidInputDException("Fields can not be empty");

        }

        if (employee.getMobno() <= 0) {
            logger.warn("number should be greater than zero");
            throw new InvalidInputDException("Mobile number must be greater than 0");
        }
        if(employee.getAddress()==null){
            logger.warn("address can not be null");
            throw  new RequiredFieldException("Field may not be null");
        }
        if(employee.getAddress().isEmpty()){
            logger.warn("name can not be empty");
            throw  new InvalidInputDException("Fields can not be empty");
        }

        return employeeRepository.save(employee);
    }
    @Override
    public List<Employee> getAll(){
  logger.info("get all started");
        return employeeRepository.findAll();
    }
    @Override
    public Optional<Employee> getById(Long id){
logger.info("get by id method started");
        return employeeRepository.findById(id);
    }
    @Override

    public Employee updateEmployee(Long id,Employee updateEmployee){
        logger.info("update method started");
       Employee emp=employeeRepository.findById(id).orElseThrow(()-> new IdNotFoundException("id not found"));
       emp.setName(updateEmployee.getName());
       emp.setMobno(updateEmployee.getMobno());
       emp.setAddress(updateEmployee.getAddress());
return employeeRepository.save(emp);
    }
    @Override
    public void deleteEmployee(Long id){
        logger.info("deleted method started");
        Employee emp1=employeeRepository.findById(id).orElseThrow(()-> new IdNotFoundException("id not found"));
        employeeRepository.delete(emp1);
    }
}
