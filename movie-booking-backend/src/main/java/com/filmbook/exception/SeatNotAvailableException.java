package com.filmbook.exception;

public class SeatNotAvailableException extends RuntimeException{
	public SeatNotAvailableException() {
		super("Seat not available!");
	}
}
