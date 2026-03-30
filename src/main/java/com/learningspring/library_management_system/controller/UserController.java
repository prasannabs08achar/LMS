package com.learningspring.library_management_system.controller;

import com.learningspring.library_management_system.model.User;
import com.learningspring.library_management_system.service.JwtService;
import com.learningspring.library_management_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class UserController {

    @Autowired
    private JwtService jwtService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserService userService;
    @PostMapping("register")
    public ResponseEntity<?> register(@RequestBody User user){
        User saveUser=userService.saveUser(user);
        return new ResponseEntity<>(saveUser, HttpStatus.OK);
    }

    @PostMapping("login")
    public ResponseEntity<?> login(@RequestBody User user){
        if(user.getUsername()==null || user.getPassword()==null || user.getRole()==null){
            throw new RuntimeException("All the fields are mandatory");
        }

        Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
        if(!authentication.isAuthenticated()){
            System.out.println("Hello world");
            throw new RuntimeException("User not authenticated");
        }
        return new ResponseEntity<>(jwtService.getnerateToken(user.getUsername()),HttpStatus.OK);
    }
}
