package com.example.demo.Service;

import org.springframework.stereotype.Service;

@Service
public class DhcpService {

	  private int counter = 10;

	    public String allocateIp() {

	        return "192.168.1." + counter++;
	    }
	}
