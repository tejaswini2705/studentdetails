package com.globalException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class StudentGlobalException {
	@ExceptionHandler(AgeNotFoundException.class)
	public ResponseEntity<Object> AgeNot(AgeNotFoundException g)
	{
		return new ResponseEntity<Object>(g.getMessage(),HttpStatus.BAD_REQUEST);
	}

}
