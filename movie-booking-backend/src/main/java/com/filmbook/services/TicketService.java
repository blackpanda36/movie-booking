package com.filmbook.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.filmbook.convertor.TicketConvertor;
import com.filmbook.entities.Show;
import com.filmbook.entities.ShowSeat;
import com.filmbook.entities.Ticket;
import com.filmbook.entities.User;
import com.filmbook.exception.SeatNotAvailableException;
import com.filmbook.exception.ShowDoesNotExistException;
import com.filmbook.exception.UserDoesNotExistException;
import com.filmbook.repositories.ShowRepository;
import com.filmbook.repositories.TicketRepository;
import com.filmbook.repositories.UserRepository;
import com.filmbook.request.TicketRequest;
import com.filmbook.response.TicketResponse;

@Service
public class TicketService {
	@Autowired
	private ShowRepository showRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private TicketRepository ticketRepository;
	
	public TicketResponse ticketBooking(TicketRequest ticketRequest) {
		Optional<Show> showOpt= showRepository.findById(ticketRequest.getShowId());
		if(showOpt.isEmpty()) {
			throw new ShowDoesNotExistException();
		}
		Optional<User> userOpt = userRepository.findById(ticketRequest.getUserId());
		if(userOpt.isEmpty()) {
			throw new UserDoesNotExistException();
		}
		User user = userOpt.get();
		Show show = showOpt.get();

		
		Boolean isSeatAvailable = isSeatAvailable(show.getShowSeatList(),ticketRequest.getRequestedSeats());
		if(!isSeatAvailable) {
			throw new SeatNotAvailableException();
		}
		
		int totalPrice = getPriceAndAssignSeats(show.getShowSeatList(), ticketRequest.getRequestedSeats());
		String seats = listToString(ticketRequest.getRequestedSeats());
		
		LocalDate date = LocalDate.now();
		Ticket ticket = new Ticket();
		ticket.setBookedSeats(seats);
		ticket.setShow(show);
		ticket.setTotalTicketsPrice(totalPrice);
		ticket.setShow(show);
		ticket.setUser(user);
		ticket.setBooked_date(date);
		
		ticket = ticketRepository.save(ticket);
		user.getTicketList().add(ticket);
		show.getShowTicket().add(ticket);
		userRepository.save(user);
		showRepository.save(show);
		
		return TicketConvertor.returnTicket(show, ticket);
	}
	
	private Boolean isSeatAvailable(List<ShowSeat> showSeatList , List<String> requestSeats) {
		for(ShowSeat showSeat: showSeatList) {
			String seatNo = showSeat.getSeat_no();
			if(requestSeats.contains(seatNo) && !showSeat.isAvailable()) {
				return false;
			}
		}
		return true;
	}
	private int getPriceAndAssignSeats(List<ShowSeat> showSeatList , List<String> requestSeats) {
		int totalAmount = 0;
		for(ShowSeat showSeat:showSeatList) {
			if(requestSeats.contains(showSeat.getSeat_no())) {
				totalAmount = totalAmount+showSeat.getPrice();
				showSeat.setAvailable(false);
			}
		}
		return totalAmount;
	}
	private String listToString(List<String> tickets) {
		StringBuilder sb = new StringBuilder();
		for(String s:tickets) {
			sb.append(s).append(',');
		}
		return sb.toString();
	}
	
}
