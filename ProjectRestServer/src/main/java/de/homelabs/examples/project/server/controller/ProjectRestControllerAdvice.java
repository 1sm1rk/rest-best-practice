package de.homelabs.examples.project.server.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import de.homelabs.examples.project.server.domain.ProjectException;

@RestControllerAdvice
public class ProjectRestControllerAdvice {

	@ExceptionHandler(ProjectException.class)
	@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
	public ProblemDetail handleProjectException(ProjectException ex) {
		return ProblemDetail.forStatusAndDetail(HttpStatus.SERVICE_UNAVAILABLE, ex.getLocalizedMessage());
	}
}
