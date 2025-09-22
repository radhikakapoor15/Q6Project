package com.example.Q6.serviceImpl;

import com.example.Q6.entity.User;
import com.example.Q6.exception.IdNotFoundException;
import com.example.Q6.exception.InvalidInputDException;
import com.example.Q6.exception.RequiredFieldException;
import com.example.Q6.repository.UserRepository;
import com.example.Q6.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    public static final Logger logger= LoggerFactory.getLogger(UserServiceImpl.class);
    @Autowired
    UserRepository userRepository;
    public User saveUser(User user){
        logger.info("save method started");
        if(user.getUsername()==null){
            logger.warn("name can not be null");
            throw  new RequiredFieldException("Field may not be null");
        }
        if(user.getUsername().isEmpty()){
            logger.warn("name can not be empty");
            throw  new InvalidInputDException("Fields cant be empty");
        }
        return userRepository.save(user);
    }
    public List<User> getAll()
    {
        logger.info("get all method started");
        return userRepository.findAll();
    }
    public User getById(Long id){
        logger.info("get by id method started");
        return userRepository.findById(id).orElseThrow(()-> new IdNotFoundException("Id not found"));
    }
    public User updateUser(Long id,User user){
        logger.info("update method started");
        User user1=userRepository.findById(id).orElseThrow(()-> new IdNotFoundException("id not found"));
        user1.setUsername(user.getUsername());
        user1.setPassword(user.getPassword());
        return userRepository.save(user1);
    }
    public void deleteUser(Long id){
        logger.info("delete method started");
        User user2=getById(id);
        userRepository.delete(user2);
    }
}
