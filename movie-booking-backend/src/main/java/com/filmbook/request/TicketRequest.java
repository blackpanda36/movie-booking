package com.filmbook.request;

import java.util.List;

public class TicketRequest {
	private int userId;
	private int showId;
	List<String> requestedSeats;
	public TicketRequest() {
		super();
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getShowId() {
		return showId;
	}
	public void setShowId(int showId) {
		this.showId = showId;
	}
	public List<String> getRequestedSeats() {
		return requestedSeats;
	}
	public void setRequestedSeats(List<String> requestedSeats) {
		this.requestedSeats = requestedSeats;
	}
}
