package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Service.DnsService;
@RestController
@RequestMapping("/dns")
public class DnsController {
	@Autowired
	    DnsService dnsService;

	    @GetMapping("/resolve")
	    public String resolve(
	            @RequestParam String domain) {

	        return dnsService.resolve(domain);
	    }
	}

