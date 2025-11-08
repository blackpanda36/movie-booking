package com.filmbook.request;

import java.sql.Date;

public class ShowTimingRequest {
	private Date date;
	private int theater_id;
	private int movie_id;
	
	public ShowTimingRequest() {
		super();
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public int getTheater_id() {
		return theater_id;
	}

	public void setTheater_id(int theater_id) {
		this.theater_id = theater_id;
	}

	public int getMovie_id() {
		return movie_id;
	}

	public void setMovie_id(int movie_id) {
		this.movie_id = movie_id;
	}
	
}
