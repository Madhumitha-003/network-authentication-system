package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.Service.VlanService;
@RestController
@RequestMapping("/vlan")
public class VlanController {
	 @Autowired
	    VlanService vlanService;

	    @GetMapping("/assign")
	    public String assign(@RequestParam String role) {

	        return vlanService.assignVlan(role);
	    }
	}
