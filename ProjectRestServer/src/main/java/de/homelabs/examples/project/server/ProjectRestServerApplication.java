package de.homelabs.examples.project.server;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class ProjectRestServerApplication {
	private final static Logger logger = LoggerFactory.getLogger(ProjectRestServerApplication.class);
	
	public static void main(String[] args) {
		SpringApplication.run(ProjectRestServerApplication.class, args);
		
	}

}
