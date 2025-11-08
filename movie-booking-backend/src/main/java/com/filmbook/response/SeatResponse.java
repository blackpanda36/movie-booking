package com.filmbook.response;

import com.filmbook.enums.SeatType;



public class SeatResponse {
	private int seat_id;
	private SeatType seat_type;
	private String seat_no;
	private int price;
	private boolean isAvailable;
	public int getSeat_id() {
		return seat_id;
	}
	public void setSeat_id(int seat_id) {
		this.seat_id = seat_id;
	}
	public SeatType getSeat_type() {
		return seat_type;
	}
	public void setSeat_type(SeatType seat_type) {
		this.seat_type = seat_type;
	}
	public String getSeat_no() {
		return seat_no;
	}
	public void setSeat_no(String seat_no) {
		this.seat_no = seat_no;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public boolean isAvailable() {
		return isAvailable;
	}
	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	public SeatResponse(int seat_id, SeatType seat_type, String seat_no, int price, boolean isAvailable) {
		super();
		this.seat_id = seat_id;
		this.seat_type = seat_type;
		this.seat_no = seat_no;
		this.price = price;
		this.isAvailable = isAvailable;
	}
	public SeatResponse() {
		super();
	}
	
}
