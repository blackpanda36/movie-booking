package com.filmbook.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmbook.entities.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Integer>{

}
