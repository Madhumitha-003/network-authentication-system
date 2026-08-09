package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Service.AuthService;

@RestController
@RequestMapping("/auth")

public class AuthController {

	

	
	

	    @Autowired
	    private AuthService service;

	    @PostMapping("/login")
	    public String login(
	            @RequestParam String username,
	            @RequestParam String password){

	        return service.authenticate(
	                username,
	                password);
	    }
	}

