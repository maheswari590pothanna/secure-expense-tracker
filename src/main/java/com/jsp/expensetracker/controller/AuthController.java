package com.jsp.expensetracker.controller;

import com.jsp.expensetracker.entity.User;
import com.jsp.expensetracker.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
   @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
    	System.out.println(user.getName());
    	System.out.println(user.getEmail());
        return ResponseEntity.ok(userService.registerUser(user));
    }
}

