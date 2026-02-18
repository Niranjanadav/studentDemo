package com.niranjan.customExceptions;

public class NoStudentExistException extends RuntimeException{

	private static final long serialVersionUID = 1L;

	public NoStudentExistException(String exception) {
		super(exception);
	}
	
}
