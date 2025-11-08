package com.filmbook.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.filmbook.request.ShowRequest;
import com.filmbook.request.ShowSeatRequest;
import com.filmbook.services.ShowService;

@RestController
@RequestMapping("/show")
public class ShowController {
	@Autowired
	private ShowService showService;
	@PostMapping("/addNew")
	public ResponseEntity<String> addShow(@RequestBody ShowRequest showRequest){
		try {
			String result = showService.addShow(showRequest);
			return new ResponseEntity<String>(result,HttpStatus.CREATED);
		}catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	@PostMapping("/assosiateSeat")
	public ResponseEntity<String> assosiateShowSeats(@RequestBody ShowSeatRequest showSeatRequest){
		try {
			String result = showService.assosiateShowSeats(showSeatRequest);
			return new ResponseEntity<String>(result,HttpStatus.CREATED);
		}
		catch(Exception e) {
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
}
