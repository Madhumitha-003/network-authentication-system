package com.example.demo.model;


import jakarta.persistence.*;

@Entity
public class Ticket {
	

	
	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int id;

	    private String issue;

	    private String status;

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id=id;
	    }

	    public String getIssue() {
	        return issue;
	    }

	    public void setIssue(String issue) {
	        this.issue=issue;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status=status;
	    }
	}

