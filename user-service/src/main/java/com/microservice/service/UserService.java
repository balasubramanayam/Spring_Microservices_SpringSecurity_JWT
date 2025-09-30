package com.microservice.service;

import com.microservice.dao.UserDao;
import com.microservice.model.User;
import com.microservice.util.JwtService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired 
    private UserDao userDao; 
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public String saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userDao.save(user);
        return "user added to the system";
    }   

    public String generateToken(String username) {
        return jwtService.generateToken(username);
    }

  

}