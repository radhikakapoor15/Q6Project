package com.example.Q6.serviceImpl;

import com.example.Q6.entity.Performance;
import com.example.Q6.exception.IdNotFoundException;
import com.example.Q6.exception.InvalidInputDException;
import com.example.Q6.exception.RequiredFieldException;
import com.example.Q6.repository.PerformanceRepository;
import com.example.Q6.service.PerformanceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerformanceServiceImpl implements PerformanceService {
    public static final Logger logger= LoggerFactory.getLogger( PerformanceServiceImpl.class);
    @Autowired
    PerformanceRepository performanceRepository;
    @Override
    public Performance savePerformance(Performance performance){
        logger.info("save method started");
        if(performance.getName()==null){
            logger.warn("Name can not be null");
            throw  new RequiredFieldException("Field may not be null");
        }
        if(performance.getName().isEmpty()){
            logger.warn("Name can not be empty");
            throw  new InvalidInputDException("Fields cant be empty");
        }
       return performanceRepository.save(performance);

    }
    @Override
    public List<Performance> getAll()
    {
        logger.info("get all method started");
        return performanceRepository.findAll();
    }
    @Override
    public Performance getById(Long id){
        logger.info("get by id method started");
        return performanceRepository.findById(id).orElseThrow(()-> new IdNotFoundException("id not found"));
    }
    @Override
    public Performance updatePerformance(Long id,Performance performance){
        logger.info("update method started");
       Performance per= performanceRepository.findById(id).orElseThrow(()-> new IdNotFoundException("id not found"));
       per.setEmpid(performance.getEmpid());
       per.setName(performance.getName());
       per.setPerformancereview(performance.getPerformancereview());
       per.setDescription(performance.getDescription());
       return performanceRepository.save(per);
    }
    @Override
    public void deletePerformance(Long id){
        logger.info("delete method started");
        Performance per1=getById(id);
         performanceRepository.delete(per1);
    }
}
