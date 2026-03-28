package de.homelabs.examples.project.server.domain;

@SuppressWarnings("serial")
public class ProjectException extends RuntimeException {

	public ProjectException(String errorMessage) {
		super(errorMessage);
	}

}
