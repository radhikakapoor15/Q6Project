package com.example.Q6.controller;

import com.example.Q6.entity.User;
import com.example.Q6.exception.IdNotFoundException;
import com.example.Q6.exception.InvalidInputDException;
import com.example.Q6.exception.RequiredFieldException;
import com.example.Q6.service.EmployeeService;
import com.example.Q6.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
//@CrossOrigin("*")
//@CrossOrigin(origins="")
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    UserService userService;
    @PostMapping("/registration")
    public ResponseEntity<?> Registration(@RequestBody User user){
        try {
            User user1 = userService.saveUser(user);
            HashMap<String,Object> r=new HashMap<>();
            r.put("id",user1.getId());
            r.put("name",user1.getUsername());
            return ResponseEntity.status(HttpStatus.CREATED).body(r);
        }
        catch (RequiredFieldException e){
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch (InvalidInputDException e){
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error while saving user");
        }
    }
    @GetMapping("/getAll")
    public ResponseEntity<?> getALl(){
        try {
            List<User> user2 = userService.getAll();
            return ResponseEntity.ok(user2);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error while getting all user");
        }
    }
    @GetMapping("/getbyid/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        try {
           User user= userService.getById(id);
           return ResponseEntity.status(HttpStatus.OK).body("Getting id successfully");
        }catch (IdNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("id not found");
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while getting id");
        }
    }
    @PutMapping("/update/{id}")
public ResponseEntity<?> updateUser(@PathVariable Long id,@RequestBody User user){
        try {
            User user1= userService.updateUser(id, user);
            return ResponseEntity.status(HttpStatus.OK).body("Update Successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while updating id");
        }
}
@DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id){
        try {
            userService.deleteUser(id);
            return ResponseEntity.status(HttpStatus.OK).body("Deleted Successfully");
        }catch (IdNotFoundException e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("id not found");
    }
        catch (Exception e){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error "+e.getMessage());
    }
}

}
