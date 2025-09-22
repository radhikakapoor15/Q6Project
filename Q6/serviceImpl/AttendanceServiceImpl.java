package com.example.Q6.serviceImpl;

import com.example.Q6.entity.Attendance;
import com.example.Q6.exception.IdNotFoundException;
import com.example.Q6.exception.InvalidInputDException;
import com.example.Q6.exception.RequiredFieldException;
import com.example.Q6.repository.AttendanceRepository;
import com.example.Q6.service.AttendanceService;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AttendanceServiceImpl implements AttendanceService {
    public static final Logger logger= LoggerFactory.getLogger(AttendanceServiceImpl.class);
    @Autowired
    AttendanceRepository attendanceRepository;

    @Override
    public Attendance AttendanceSave(Attendance attendance) {
        logger.info("save method started");
        if(attendance.getName()==null){
            logger.warn("name can not be null");
            throw  new RequiredFieldException("Field may not be null");
        }
        if(attendance.getName().isEmpty()){
            logger.warn("name can not be empty");
            throw  new InvalidInputDException("Fields cant be empty");
        }
         return attendanceRepository.save(attendance);
    }
    @Override
    public List<Attendance> getAll(){
        logger.info("getall method started");
        return attendanceRepository.findAll();
        }
        @Override
    public Optional<Attendance> getById(Long id){
        logger.info("get by id started");
        return attendanceRepository.findById(id);
                //.orElseThrow(()-> new RuntimeException("Id not found"));
    }
    @Override
    public Attendance updateAttendance(Long id,Attendance attendance) {
        logger.info("update method started");
        Optional<Attendance> att = attendanceRepository.findById(id);
        if (att.isPresent()) {
            Attendance att1 = att.get();
            att1.setName(attendance.getName());
            att1.setPresenty(attendance.getPresenty());
            return attendanceRepository.save(att1);
        }
        else{
            throw new IdNotFoundException("Id not found");
        }

    }
    @Override
    public void deleteAttendance(Long id){
        logger.info("delete method started");
        Attendance att2=getById(id).orElseThrow(()-> new IdNotFoundException("id not found"));
        attendanceRepository.delete(att2);
    }
    }


