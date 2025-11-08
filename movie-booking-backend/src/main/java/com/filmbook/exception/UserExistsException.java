package com.filmbook.exception;

public class UserExistsException extends RuntimeException{
	public UserExistsException() {
		super("User exists!");
	}
}
