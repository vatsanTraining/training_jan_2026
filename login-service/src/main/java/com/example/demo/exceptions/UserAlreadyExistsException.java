package com.example.demo.exceptions;

public class UserAlreadyExistsException extends Exception {

	private static final long serialVersionUID = 1L;
	private String message;
	
	public UserAlreadyExistsException(String message) {
		super(message);
		this.message = message;
	}
	
	
}
