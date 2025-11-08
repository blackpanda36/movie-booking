package com.filmbook.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.filmbook.entities.ShowSeat;
import com.filmbook.request.TheaterRequest;
import com.filmbook.request.TheaterSeatRequest;
import com.filmbook.response.SeatResponse;
import com.filmbook.services.TheaterService;

@RestController
@RequestMapping("/theater")
@CrossOrigin(origins = "http://localhost:5173")
public class TheaterController {
	@Autowired
	private TheaterService theaterService;
	
	@PostMapping("/addTheater")
	public ResponseEntity<String> addTheater(@RequestBody TheaterRequest theaterRequest){
		try {
			String result = theaterService.addTheater(theaterRequest);
			return new ResponseEntity<String>(result,HttpStatus.CREATED);
		}
		catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping("/addTheaterSeat")
	public ResponseEntity<String> addTheaterSeat(@RequestBody TheaterSeatRequest theaterSeatRequest){
		try {
			String result = theaterService.addTheaterSeats(theaterSeatRequest);
			return new ResponseEntity<String>(result,HttpStatus.CREATED);
		}
		catch (Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	@GetMapping("/getTheaterSeats/{screenId}")
	public ResponseEntity<?> getTheaterSeat(@PathVariable int screenId){
		try {
			List<SeatResponse> seatList = theaterService.getTheaterSeats(screenId);
			return new ResponseEntity<List<SeatResponse>>(seatList,HttpStatus.ACCEPTED);
		}
		catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
}
