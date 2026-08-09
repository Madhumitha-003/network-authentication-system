package com.example.demo.Service;

import org.springframework.stereotype.Service;

@Service
public class VlanService {

	
	
	
	    public String assignVlan(String role) {

	        if(role.equalsIgnoreCase("ADMIN")) {
	            return "VLAN 10 Assigned";
	        }

	        if(role.equalsIgnoreCase("EMPLOYEE")) {
	            return "VLAN 20 Assigned";
	        }

	        return "VLAN 99 Guest Network";
	    }
	}

