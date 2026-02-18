package com.niranjan.globalExceptionHandler;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.niranjan.customExceptions.NoStudentExistException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(NoStudentExistException.class)
	public String noStudentExceptionHandler(NoStudentExistException ex) {
		return ex.getMessage();
	}
	
	
}
