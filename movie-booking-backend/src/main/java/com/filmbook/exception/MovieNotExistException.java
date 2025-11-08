package com.filmbook.exception;

public class MovieNotExistException extends RuntimeException{

	public MovieNotExistException() {
		super("The movie not exist in the movie table!");
	}
	
}
