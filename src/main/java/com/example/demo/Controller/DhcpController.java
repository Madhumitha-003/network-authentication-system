package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.Service.DhcpService;
@RestController
@RequestMapping("/dhcp")
public class DhcpController {

	

	    @Autowired
	    DhcpService dhcpService;

	    @GetMapping("/allocate")
	    public String allocateIp() {

	        return dhcpService.allocateIp();
	    }
	}

