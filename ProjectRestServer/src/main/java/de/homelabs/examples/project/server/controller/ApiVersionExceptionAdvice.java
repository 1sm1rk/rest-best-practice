package de.homelabs.examples.project.server.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.accept.InvalidApiVersionException;
import org.springframework.web.accept.MissingApiVersionException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiVersionExceptionAdvice {

	@ExceptionHandler(MissingApiVersionException.class)
	public ProblemDetail handleMissingVersion(MissingApiVersionException ex) {
		return ProblemDetail.forStatusAndDetail(
				HttpStatus.BAD_REQUEST, 
				ex.getLocalizedMessage()+" use X-API-VERSION");
	}
	
	@ExceptionHandler(InvalidApiVersionException.class)
	public ProblemDetail handleInvalidVersion(InvalidApiVersionException ex) {
		return ProblemDetail.forStatusAndDetail(
				HttpStatus.BAD_REQUEST, 
				ex.getLocalizedMessage());
	}
}
