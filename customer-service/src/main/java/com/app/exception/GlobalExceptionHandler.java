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

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ErrorResponse> handleConstraintViolation(ConstraintViolationException ex){
		
	  List<FieldErrorDetail> details = ex.getConstraintViolations()
		.stream()
		.map(e->new FieldErrorDetail(
				e.getPropertyPath().toString(),
				e.getMessage(),
				String.valueOf(e.getInvalidValue()))).collect(Collectors.toList());
	  
	  ErrorResponse response=new ErrorResponse(
			  LocalDateTime.now(),
			  HttpStatus.BAD_REQUEST.value(),
			  "Constaint Violation - validation error!",
			  ErrorType.CONSTRAINT_VIOLATION_ERROR,
			  details
			  );
	  
	  return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}
	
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
	
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleCustomerNotFound(CustomerNotFoundException ex){
	  
	  ErrorResponse response=new ErrorResponse(
			  LocalDateTime.now(),
			  HttpStatus.NOT_FOUND.value(),
			  ex.getMessage(),
			  ErrorType.RESOURCE_NOT_FOUND_ERROR,
			  Collections.emptyList() 
			  );
	  
	  return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}
	
	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ErrorResponse> handleEmailExists(EmailAlreadyExistsException ex){
	  
	  ErrorResponse response=new ErrorResponse(
			  LocalDateTime.now(),
			  HttpStatus.CONFLICT.value(),
			  ex.getMessage(),
			  ErrorType.CONFLICTS_ERROR,
			  Collections.emptyList() 
			  );
	  
	  return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGenericException(Exception ex){
	  
	  ErrorResponse response=new ErrorResponse(
			  LocalDateTime.now(),
			  HttpStatus.INTERNAL_SERVER_ERROR.value(),
			  "An expected error occured!",
			  ErrorType.INTERNAL_SERVER_ERROR,
			  Collections.emptyList() 
			  );
	  
	  return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	}
}
