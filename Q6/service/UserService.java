package com.example.Q6.service;

import com.example.Q6.entity.User;

import java.util.List;

public interface UserService {
    public User saveUser(User user);
    public List<User> getAll();
    public User getById(Long id);
    public User updateUser(Long id,User user);
    public void deleteUser(Long id);

}
