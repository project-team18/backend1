package com.example.careflow.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.careflow.models.Ticket;
import com.example.careflow.service.TicketService;

@RestController
@CrossOrigin(origins="http://localhost:5500")
@RequestMapping("/tickets")
public class TicketController {
	@Autowired
	private TicketService service;
	@PostMapping
	public Ticket saveTicket(@RequestBody Ticket ticket) {
        return service.saveTicket(ticket);
    }
    @GetMapping
    public List<Ticket> getAllTickets() {
        return service.getAllTickets();
    }
    @GetMapping("/{id}")
    public Ticket getTicketById(@PathVariable Long id) {
        return service.getTicketById(id);
    }
    @DeleteMapping("/{id}")
    public String deleteTicket(@PathVariable Long id) {
        service.deleteTicket(id);
        return "Ticket Deleted Successfully";
    }
}
