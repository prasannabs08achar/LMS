package com.learningspring.library_management_system.service;

import com.learningspring.library_management_system.model.User;
import com.learningspring.library_management_system.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;
    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);
    public User saveUser(User user) {
        if(user.getUsername()==null || user.getPassword()==null||user.getRole()==null){
            throw new RuntimeException("All fields are manadatory");
        }
        if(repo.existsByUsername(user.getUsername())){
            throw new RuntimeException("User already present");
        }
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }
}
