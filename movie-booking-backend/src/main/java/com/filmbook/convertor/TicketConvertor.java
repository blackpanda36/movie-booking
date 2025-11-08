package com.filmbook.convertor;

import com.filmbook.entities.Show;
import com.filmbook.entities.Ticket;
import com.filmbook.response.TicketResponse;

public class TicketConvertor {
	public static TicketResponse returnTicket(Show show ,Ticket ticket) {
		TicketResponse ticketResponse = new TicketResponse();
		ticketResponse.setBookedSeats(ticket.getBookedSeats());
		ticketResponse.setMovieName(show.getMovie().getMovieName());
		ticketResponse.setDate(ticket.getBooked_date());
		ticketResponse.setTheaterName(show.getTheater().getName());
		ticketResponse.setTime(show.getShow_time());
		ticketResponse.setTotalPrice(ticket.getTotalTicketsPrice());
		
		return ticketResponse;
	}
}
