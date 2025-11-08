package com.filmbook.response;

import java.time.LocalDate;
import java.time.LocalTime;

public class ShowResponse {
	private Integer show_id;
	private LocalTime show_time;
	private LocalDate show_date;
	
	public ShowResponse(Integer show_id, LocalTime show_time, LocalDate show_date) {
		super();
		this.show_id = show_id;
		this.show_time = show_time;
		this.show_date = show_date;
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
	
}
