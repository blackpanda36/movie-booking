package com.filmbook.exception;

public class TheaterAlreadyExistsException extends RuntimeException{
	public TheaterAlreadyExistsException() {
		super("The theater is already exists!");
	}
}
