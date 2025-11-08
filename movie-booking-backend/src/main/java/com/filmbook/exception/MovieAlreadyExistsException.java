package com.filmbook.exception;

public class MovieAlreadyExistsException extends RuntimeException{

	public MovieAlreadyExistsException() {
		super("movie already exist with same name and language!");
	}
}
