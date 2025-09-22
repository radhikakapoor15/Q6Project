package com.example.Q6.controller;

import com.example.Q6.entity.Attendance;
import com.example.Q6.entity.Employee;
import com.example.Q6.exception.IdNotFoundException;
import com.example.Q6.exception.InvalidInputDException;
import com.example.Q6.exception.RequiredFieldException;
import com.example.Q6.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {
    @Autowired
    AttendanceService attendanceService;

    @PostMapping
    public ResponseEntity<?> saveAttendance(@RequestBody Attendance attendance){
        try {
            Attendance att = attendanceService.AttendanceSave(attendance);
            HashMap<String,Object> r=new HashMap<>();
            r.put("id",att.getId());
            r.put("name",att.getName());
            return ResponseEntity.status(HttpStatus.CREATED).body(r);
        }catch (RequiredFieldException e){
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch (InvalidInputDException e){
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while saving");
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllAttendance(){
        try {
            List<Attendance> att1 = attendanceService.getAll();
            return ResponseEntity.ok(att1);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while getting all");
        }
    }
    @GetMapping("/getbyid/{id}")
    public ResponseEntity<?> getAttendanceById(@PathVariable Long id){
        try{
       Optional<Attendance> att1=attendanceService.getById(id);

      if (att1.isPresent()){
          return ResponseEntity.ok(att1);
      }else {
          throw new IdNotFoundException("Attendance with id " + id + " not found");
      }
    }catch (IdNotFoundException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }catch(Exception e){return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while get employee");
        }
    }
    @PutMapping("update/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id,@RequestBody Attendance attendance){
        try {
            Attendance att4 = attendanceService.updateAttendance(id, attendance);
            return ResponseEntity.status(HttpStatus.OK).body("Update Success");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while updating all");
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id){
        try {
            attendanceService.deleteAttendance(id);
            return ResponseEntity.status(HttpStatus.OK).body("Deleted Successfully");
        } catch (IdNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("id not found");
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error "+e.getMessage());
        }
}}
