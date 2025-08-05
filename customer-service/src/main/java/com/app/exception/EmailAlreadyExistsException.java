package com.app.exception;

public class EmailAlreadyExistsException extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1993781234849978444L;

	public EmailAlreadyExistsException(String message) {
		super(message);
		
	}
}
