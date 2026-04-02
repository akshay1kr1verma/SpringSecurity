package com.akshay.security.SpringSecurity.controller;

import com.akshay.security.SpringSecurity.entity.UserAuthEntity;
import com.akshay.security.SpringSecurity.service.UserAuthEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class UserAuthController {
    @Autowired
    private UserAuthEntityService userAuthEntityService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping
    public String home() {
        return "Welcome, you are logged in!";
    }

    @PostMapping("auth/register")
    public ResponseEntity<String> register(@RequestBody UserAuthEntity userAuthDetails) {
        //Hash the password before saving
        userAuthDetails.setPassword(passwordEncoder.encode(userAuthDetails.getPassword()));
        //save user
        userAuthEntityService.save(userAuthDetails);
        return ResponseEntity.ok("User registered successfully");
    }
}
