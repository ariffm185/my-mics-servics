package com.app.exception;

public class ProductNotFoundException extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8270188200865099820L;

	public ProductNotFoundException(String message) {
		super(message);
		
	}

	
}
