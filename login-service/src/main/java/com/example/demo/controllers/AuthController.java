package com.example.demo.controllers;

import com.example.demo.dto.RegistrationRequest;
import com.example.demo.exceptions.UserAlreadyExistsException;
import com.example.demo.services.UserServiceImpl;
import com.example.demo.utils.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private UserService userService; 
    
    
    

    
    public AuthController(UserService userService) {
		super();
		this.userService = userService;
	}

	@PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody RegistrationRequest request) throws UserAlreadyExistsException {
         userService.registerNewUser(request); 
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully!");
    }

        



}