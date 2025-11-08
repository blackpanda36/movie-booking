package com.filmbook.exception;

public class UserDoesNotExistException extends RuntimeException{
	public UserDoesNotExistException() {
		super("User not exists!");
	}
}
