package com.filmbook.request;

import java.time.LocalDate;
import java.time.LocalTime;

public class ShowRequest {
	private Integer show_id;
	private LocalTime show_time;
	private LocalDate show_date;
	private int movie_id;
	private int theater_id;
	public int getMovie_id() {
		return movie_id;
	}
	public void setMovie_id(int movie_id) {
		this.movie_id = movie_id;
	}
	public Integer getShow_id() {
		return show_id;
	}
	public void setShow_id(Integer show_id) {
		this.show_id = show_id;
	}
	public LocalTime getShow_time() {
		return show_time;
	}
	public void setShow_time(LocalTime show_time) {
		this.show_time = show_time;
	}
	public LocalDate getShow_date() {
		return show_date;
	}
	public void setShow_date(LocalDate show_date) {
		this.show_date = show_date;
	}
	
	public int getTheater_id() {
		return theater_id;
	}
	public void setTheater_id(int theater_id) {
		this.theater_id = theater_id;
	}
	public ShowRequest() {
		super();
	}
	
}
