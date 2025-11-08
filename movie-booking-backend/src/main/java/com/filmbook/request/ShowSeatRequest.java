package com.filmbook.request;


public class ShowSeatRequest {
	private int show_id;
	private int priceOfClassicSeat;
	private int priceOfPremiumSeat;
	
	public int getShow_id() {
		return show_id;
	}

	public void setShow_id(int show_id) {
		this.show_id = show_id;
	}

	public int getPriceOfClassicSeat() {
		return priceOfClassicSeat;
	}

	public void setPriceOfClassicSeat(int priceOfClassicSeat) {
		this.priceOfClassicSeat = priceOfClassicSeat;
	}

	public int getPriceOfPremiumSeat() {
		return priceOfPremiumSeat;
	}

	public void setPriceOfPremiumSeat(int priceOfPremiumSeat) {
		this.priceOfPremiumSeat = priceOfPremiumSeat;
	}

	public ShowSeatRequest() {
		super();
	}
}
