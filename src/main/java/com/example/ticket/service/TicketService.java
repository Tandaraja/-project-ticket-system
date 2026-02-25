package com.example.ticket.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.ticket.model.Ticket;
import com.example.ticket.repository.TicketRepository;

@Service
public class TicketService {
    private final TicketRepository repository;

    public TicketService(TicketRepository repository) {
        this.repository = repository;
    }

    public List<Ticket> getAllTickets() {
        return repository.findAll();
    }

    public Optional<Ticket> getTicketById(Long id) {
        return repository.findById(id);
    }

    public Ticket createTicket(Ticket ticket) {
        return repository.save(ticket);
    }

    public Ticket updateTicket(Long id, Ticket updatedTicket) {
        return repository.findById(id).map(ticket -> {
            ticket.setTitle(updatedTicket.getTitle());
            ticket.setDescription(updatedTicket.getDescription());
            ticket.setStatus(updatedTicket.getStatus());
            return repository.save(ticket);
        }).orElseThrow(() -> new RuntimeException("Ticket not found"));
    }

    public void deleteTicket(Long id) {
        repository.deleteById(id);
    }

}