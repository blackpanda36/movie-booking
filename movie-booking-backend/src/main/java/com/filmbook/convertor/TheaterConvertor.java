package com.filmbook.convertor;

import com.filmbook.entities.Theater;
import com.filmbook.request.TheaterRequest;

public class TheaterConvertor {
	public static Theater theaterDTOToTheater(TheaterRequest theaterRequest) {
		Theater theater = new Theater();
		theater.setName(theaterRequest.getName());
		theater.setLocation(theaterRequest.getAddress());
		
		return theater;
	}
}
