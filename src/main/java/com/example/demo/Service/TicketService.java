package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Ticket;
import com.example.demo.Repository.TicketRepository;
@Service
public class TicketService {

	
	    @Autowired
	    TicketRepository repository;

	    public Ticket createTicket(
	            String issue) {

	        Ticket ticket = new Ticket();

	        ticket.setIssue(issue);
	        ticket.setStatus("OPEN");

	        return repository.save(ticket);
	    }
	}

