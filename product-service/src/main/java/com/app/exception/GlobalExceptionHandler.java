package com.app.exception;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleMethodArgumentException(MethodArgumentNotValidException ex){
		
		List<FieldErrorDetail> detail = ex.getBindingResult()
		.getFieldErrors()
		.stream()
		.map(error->new FieldErrorDetail(
				error.getField(),
				error.getDefaultMessage(),
				String.valueOf(error.getRejectedValue())))
		.collect(Collectors.toList());
		
	  
	  ErrorResponse response=new ErrorResponse(
			  LocalDateTime.now(),
			  HttpStatus.BAD_REQUEST.value(),
			  "Validation Error!",
			  ErrorType.VALIDATION_ERROR,
			  detail
			  );
	  
	  return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleProductNotFound(ProductNotFoundException ex) {

	    ErrorResponse response = new ErrorResponse(
	            LocalDateTime.now(),
	            HttpStatus.NOT_FOUND.value(),
	            ex.getMessage(),
	            ErrorType.RESOURCE_NOT_FOUND_ERROR,
	            Collections.emptyList()
	    );

	    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
	    
	    ErrorResponse response = new ErrorResponse(
	            LocalDateTime.now(),
	            HttpStatus.INTERNAL_SERVER_ERROR.value(),
	            "An unexpected error occurred!",
	            ErrorType.INTERNAL_SERVER_ERROR,
	            Collections.emptyList()
	    );

	    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	}

}