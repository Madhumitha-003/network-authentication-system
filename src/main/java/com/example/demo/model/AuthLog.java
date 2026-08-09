package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="auth_logs")
public class AuthLog {
	

	
	

	    @Id
	    @GeneratedValue(strategy=GenerationType.IDENTITY)
	    private Long id;

	    private String username;
	    private String status;

	    private LocalDateTime loginTime;

	    public AuthLog() {
	        this.loginTime=LocalDateTime.now();
	    }

	    public AuthLog(String username,String status) {
	        this.username=username;
	        this.status=status;
	        this.loginTime=LocalDateTime.now();
	    }

	    // getters setters
	}

