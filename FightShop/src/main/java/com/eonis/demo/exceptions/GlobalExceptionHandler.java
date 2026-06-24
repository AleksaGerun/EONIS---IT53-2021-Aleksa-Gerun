package com.eonis.demo.exceptions;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ExceptionModel> handleResourceNotFoundException(ResourceNotFoundException ex){
		ExceptionModel exception = new ExceptionModel(
				ex.getMessage(),
				HttpStatus.NOT_FOUND
				);

		return new ResponseEntity<>(exception, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(InvalidInputException.class)
	public ResponseEntity<ExceptionModel> handleInvalidInputException(InvalidInputException ex){
		ExceptionModel exception = new ExceptionModel(
				ex.getMessage(),
				HttpStatus.BAD_REQUEST
				);
		return new ResponseEntity<>(exception, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ExceptionModel> handleDataIntegrityViolationException(DataIntegrityViolationException ex){
		ExceptionModel exception = new ExceptionModel(
				"A record with the same unique field already exists.",
				HttpStatus.CONFLICT
				);
		return new ResponseEntity<>(exception, HttpStatus.CONFLICT);
	}

}
