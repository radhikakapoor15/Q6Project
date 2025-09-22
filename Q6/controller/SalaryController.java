package com.example.Q6.controller;

import com.example.Q6.entity.Employee;
import com.example.Q6.entity.Salary;
import com.example.Q6.exception.IdNotFoundException;
import com.example.Q6.exception.InvalidInputDException;
import com.example.Q6.exception.RequiredFieldException;
import com.example.Q6.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/salary")
public class SalaryController {
    @Autowired
    SalaryService salaryService;

    @PostMapping
    public ResponseEntity<?> SaveSalary(@RequestBody Salary salary) {
        try {
            Salary sal = salaryService.SalarySave(salary);
            HashMap<String,Object> r=new HashMap<>();
            r.put("id",sal.getId());
            r.put("name",sal.getName());
            return ResponseEntity.status(HttpStatus.CREATED).body(r);
        }catch (RequiredFieldException e){
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch (InvalidInputDException e){
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error while saving salary");
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllSalary(){
try {
    List<Salary> sal1 = salaryService.getAll();
    return ResponseEntity.ok(sal1);
} catch (Exception e) {
    return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error while getting all employee");
}
    }
    @GetMapping("/getbyid/{id}")
    public ResponseEntity<?> getSalaryById(@PathVariable Long id){
        try {
            Optional<Salary> sal= salaryService.getById(id);

                if(sal.isPresent()){
                    return ResponseEntity.ok(sal.get());
                }else {
                    throw new IdNotFoundException("Salary with id " + id + " not found");
                }
    }
        catch (IdNotFoundException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while get salary by id");
        }
    }
    @PutMapping("/update/{id}")
    public  ResponseEntity<?> updateSalary(@PathVariable Long id,@RequestBody Salary salary){
        try {
           Salary sal2= salaryService.updateSalary(id, salary);
           return ResponseEntity.status(HttpStatus.OK).body("Update Success");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while updating salary");
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePerformance(@PathVariable Long id){
        try{
            salaryService.deleteSalary(id);
         return ResponseEntity.status(HttpStatus.OK).body("Deleted Successfully");
        }catch (IdNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while deleting");
        }


    }}
