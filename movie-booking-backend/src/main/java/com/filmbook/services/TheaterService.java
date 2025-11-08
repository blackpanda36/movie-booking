package com.filmbook.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.filmbook.convertor.TheaterConvertor;
import com.filmbook.entities.ShowSeat;
import com.filmbook.entities.Theater;
import com.filmbook.entities.TheaterSeat;
import com.filmbook.enums.SeatType;
import com.filmbook.exception.TheaterAlreadyExistsException;
import com.filmbook.exception.TheaterNotExistsException;
import com.filmbook.repositories.SeatRepository;
import com.filmbook.repositories.TheaterRepository;
import com.filmbook.request.TheaterRequest;
import com.filmbook.request.TheaterSeatRequest;
import com.filmbook.response.SeatResponse;

@Service
public class TheaterService {
	@Autowired
	private TheaterRepository theaterRepository;
	
	public String addTheater(TheaterRequest theaterRequest) {
		if(theaterRepository.findByLocation(theaterRequest.getAddress())!=null) {
			throw new TheaterAlreadyExistsException();
		}
		Theater theater = TheaterConvertor.theaterDTOToTheater(theaterRequest);
		theaterRepository.save(theater);
		return "theater added successfully!";
	}
	
	public String addTheaterSeats(TheaterSeatRequest theaterSeatRequest) {
		if(theaterRepository.findByLocation(theaterSeatRequest.getAddress())==null) {
			throw new TheaterNotExistsException();
		}
		int numOfSeatInRow = theaterSeatRequest.getNumberOfSeatInRow();
		int numOfPremiumSeats = theaterSeatRequest.getNumberOfPremiumSeat();
		int numOfClassiclSeats = theaterSeatRequest.getNumberOfClassicSeat();
		String address = theaterSeatRequest.getAddress();
		Theater theater = theaterRepository.findByLocation(address);
		List<TheaterSeat> seatList = theater.getTheaterSeatList();
		int counter =1;
		int fill = 0;
		char ch ='A';
		for(int i=0;i<=numOfClassiclSeats;i++) {
			String seatNo = Integer.toString(counter)+ch;
			ch++;
			fill++;
			if(fill == numOfSeatInRow) {
				ch='A';
				fill =0;
				counter++;
			}
			TheaterSeat theaterSeat = new TheaterSeat();
			theaterSeat.setSeatNo(seatNo);
			theaterSeat.setSeatType(SeatType.NORAML);
			theaterSeat.setTheater(theater);
			seatList.add(theaterSeat);
		}
		
		
		for(int i=0;i<=numOfPremiumSeats;i++) {
			String seatNo = Integer.toString(counter)+ch;
			ch++;
			fill++;
			if(fill == numOfSeatInRow) {
				ch='A';
				fill =0;
				counter++;
			}
			TheaterSeat theaterSeat = new TheaterSeat();
			theaterSeat.setSeatNo(seatNo);
			theaterSeat.setSeatType(SeatType.PREMIUM);
			theaterSeat.setTheater(theater);
			seatList.add(theaterSeat);
		}
		theaterRepository.save(theater);
		return "seats added successfully";
	}
	@Autowired
	private SeatRepository seatRepository;
	public List<SeatResponse> getTheaterSeats(int showId){
		return seatRepository.findAllSeats(showId);
	}
}
