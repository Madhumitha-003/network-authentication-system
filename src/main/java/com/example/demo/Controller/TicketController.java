package com.example.demo.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Ticket;
import com.example.demo.Service.TicketService;

@RestController
@RequestMapping("/ticket")
public class TicketController {
	@Autowired
	    TicketService ticketService;

	    @PostMapping("/create")
	    public Ticket create(
	            @RequestParam String issue) {

	        return ticketService.createTicket(issue);
	    }
	}
