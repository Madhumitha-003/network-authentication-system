package com.example.demo.Service;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.AuthLog;
import com.example.demo.model.User;
import com.example.demo.Repository.AuthLogRepository;
import com.example.demo.Repository.UserRepository;
@Service
public class AuthService {
@Autowired
	    private UserRepository userRepo;

	    @Autowired
	    private AuthLogRepository logRepo;

	    public String authenticate(String username,
	                               String password){

	        Optional<User> user =
	                userRepo.findByUsername(username);

	        if(user.isPresent()
	                && user.get().getPassword()
	                .equals(password)) {

	            logRepo.save(
	                new AuthLog(username,
	                            "ACCESS_GRANTED"));

	            return "Network Access Granted";
	        }

	        logRepo.save(
	            new AuthLog(username,
	                        "ACCESS_DENIED"));

	        return "Network Access Denied";
	    }
	}

