package com.filmbook.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.filmbook.request.TicketRequest;
import com.filmbook.response.TicketResponse;
import com.filmbook.services.TicketService;

@RestController
@RequestMapping("/ticket")
@CrossOrigin(origins = "http://localhost:5173")
public class TicketController {
	@Autowired
	private TicketService ticketService;
	
	@PostMapping("/book")
	public ResponseEntity<Object> bookTicket(@RequestBody TicketRequest ticketRequest){
		System.out.println("request - > "+ticketRequest.getUserId()+" , "+ticketRequest.getRequestedSeats().toString());
		try {
			TicketResponse ticketResponse = ticketService.ticketBooking(ticketRequest);
			return new ResponseEntity<Object>(ticketResponse,HttpStatus.ACCEPTED);
		}
		catch(Exception e) {
			return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
}

