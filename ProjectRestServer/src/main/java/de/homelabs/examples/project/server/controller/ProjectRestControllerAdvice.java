package de.homelabs.examples.project.server.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import de.homelabs.examples.project.server.domain.ProjectException;

@RestControllerAdvice
public class ProjectRestControllerAdvice {
	private final Logger logger = LoggerFactory.getLogger(ProjectRestControllerAdvice.class);
	
	@ExceptionHandler(ProjectException.class)
	@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
	public ProblemDetail handleProjectException(ProjectException ex) {
		logger.error(ex.getLocalizedMessage());
		return ProblemDetail.forStatusAndDetail(HttpStatus.SERVICE_UNAVAILABLE, ex.getLocalizedMessage());
	}
	
	@ExceptionHandler(HttpMessageNotReadableException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ProblemDetail handleDeserializeException(HttpMessageNotReadableException ex) {
		logger.error("cannot convert incomming JSON object: {}",ex.getLocalizedMessage());
		return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "cannot convert incomming JSON object, please check the request fields");
	}
}
