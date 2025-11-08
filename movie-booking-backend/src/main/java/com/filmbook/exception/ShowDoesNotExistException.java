package com.filmbook.exception;

public class ShowDoesNotExistException extends RuntimeException{
	public ShowDoesNotExistException() {
		super("show does not exist in database!");
	}
}
