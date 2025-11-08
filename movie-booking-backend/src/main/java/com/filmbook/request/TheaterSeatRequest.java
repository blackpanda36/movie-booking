package com.filmbook.request;

public class TheaterSeatRequest {
	private String address;
	private int numberOfSeatInRow;
	private int numberOfPremiumSeat;
	private int numberOfClassicSeat;
	public TheaterSeatRequest() {
		super();
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getNumberOfSeatInRow() {
		return numberOfSeatInRow;
	}
	public void setNumberOfSeatInRow(int numberOfSeatInRow) {
		this.numberOfSeatInRow = numberOfSeatInRow;
	}
	public int getNumberOfPremiumSeat() {
		return numberOfPremiumSeat;
	}
	public void setNumberOfPremiumSeat(int numberOfPremiumSeat) {
		this.numberOfPremiumSeat = numberOfPremiumSeat;
	}
	public int getNumberOfClassicSeat() {
		return numberOfClassicSeat;
	}
	public void setNumberOfClassicSeat(int numberOfClassicSeat) {
		this.numberOfClassicSeat = numberOfClassicSeat;
	}
	
}
