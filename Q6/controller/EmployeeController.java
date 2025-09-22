package com.example.Q6.controller;

import com.example.Q6.entity.Employee;
import com.example.Q6.exception.IdNotFoundException;
import com.example.Q6.exception.InvalidInputDException;
import com.example.Q6.exception.RequiredFieldException;
import com.example.Q6.service.EmployeeService;
import com.example.Q6.serviceImpl.EmployeeServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<?> SaveEmployee(@RequestBody Employee employee){

        try {

            Employee emp = employeeService.EmployeeSave(employee);
            HashMap<String,Object> r=new HashMap<>();
            r.put("id",employee.getId());
            r.put("name",employee.getName());
            return ResponseEntity.status(HttpStatus.CREATED).body(r);
        }
        catch (RequiredFieldException e){

            return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch (InvalidInputDException e){
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch (Exception e){
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error while saving"+e.getMessage());
        }
    }
    @GetMapping("/getAll")
    public ResponseEntity<?> getAllEmployee() {
        try {

            List<Employee> emp1 = employeeService.getAll();
            return ResponseEntity.ok(emp1);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error while getting all employees");
        }
    }
    @GetMapping("/getbyid/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable Long id){
        try {
            Optional<Employee> e= employeeService.getById(id);
            if(e.isPresent()){
                return ResponseEntity.ok(e.get());
            }else {
                throw new IdNotFoundException("Employee with id " + id + " not found");
            }


        }catch (IdNotFoundException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch(Exception e){return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while get employee");
        }

        }



    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id,@RequestBody Employee employee){
        try{
         Employee emp3= employeeService.updateEmployee(id,employee);
         return  ResponseEntity.status(HttpStatus.OK).body("Update successfully");
    }catch (IdNotFoundException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while update employee");
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id){
try{
    employeeService.deleteEmployee(id);
    return ResponseEntity.status(HttpStatus.OK).body("Deleted Successfully");
} catch (IdNotFoundException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
catch (Exception e) {
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error "+e.getMessage());
}

    }
}
