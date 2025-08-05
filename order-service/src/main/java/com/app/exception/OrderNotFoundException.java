package com.app.exception;

public class OrderNotFoundException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -1855217296749115038L;

	public OrderNotFoundException(String message) {
		super(message);
	}

}
