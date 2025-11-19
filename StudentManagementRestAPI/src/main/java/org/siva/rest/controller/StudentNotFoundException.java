package org.siva.rest.controller;

public class StudentNotFoundException extends RuntimeException {
	
	public StudentNotFoundException(String msg) {
		super(msg);
	}

}
