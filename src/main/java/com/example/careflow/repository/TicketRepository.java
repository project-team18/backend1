package com.example.careflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careflow.models.Ticket;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long>  {

}
