package com.example.Q6.controller;

import com.example.Q6.entity.Performance;
import com.example.Q6.exception.IdNotFoundException;
import com.example.Q6.exception.InvalidInputDException;
import com.example.Q6.exception.RequiredFieldException;
import com.example.Q6.service.PerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("performance")

public class PerformanceController {
    @Autowired
    PerformanceService performanceService;
    @PostMapping
    public ResponseEntity<?> savePerformance(@RequestBody Performance performance){
        try {
            Performance per = performanceService.savePerformance(performance);
            HashMap<String,Object> r=new HashMap<>();
            r.put("id",per.getPerformanceid());
            r.put("name",per.getName());
            return ResponseEntity.status(HttpStatus.CREATED).body(r);

        }catch (RequiredFieldException e){
            return ResponseEntity.status(HttpStatus.CREATED).body(e.getMessage());
        }catch (InvalidInputDException e){
            return ResponseEntity.status(HttpStatus.CREATED).body(e.getMessage());
        }

        catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while saving");
        }
    }
    @GetMapping("/getAll")
    public ResponseEntity<?> getAll(){
        try {
            List<Performance> per1 = performanceService.getAll();
            return ResponseEntity.ok(per1);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while getting all id");
        }
    }
    @GetMapping("/getbyid/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        try {
            Performance per1=performanceService.getById(id);
            return ResponseEntity.status(HttpStatus.OK).body("Getting id successfully");
        }catch (IdNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while getting id");
        }

    }
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePerformance(@PathVariable Long id,@RequestBody Performance performance){
        try {
            Performance per2 = performanceService.updatePerformance(id, performance);
            return ResponseEntity.status(HttpStatus.OK).body("Update success");
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while updating");
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePerformance(@PathVariable Long id){
        try {
            performanceService.deletePerformance(id);
            return ResponseEntity.status(HttpStatus.OK).body("Deleted Successfully");
        }catch (IdNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error "+e.getMessage());
        }

    }
}
