package com.filmbook.exception;

public class TheaterNotExistsException extends RuntimeException {
	public TheaterNotExistsException() {
		super("Theater not exists!");
	}
}
