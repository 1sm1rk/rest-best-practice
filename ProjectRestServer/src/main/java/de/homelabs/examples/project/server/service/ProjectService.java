package de.homelabs.examples.project.server.service;

import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import de.homelabs.examples.project.server.domain.Project;
import de.homelabs.examples.project.server.domain.ProjectException;

@Service
public class ProjectService {

	private final InMemoryProjectStore projectStore;
	
	public ProjectService(InMemoryProjectStore projectStore) {
		this.projectStore = projectStore;
	}
	
	public List<Project> getAllProjects() {
		//simulate errors
		if (new Random().nextBoolean()) 
			return projectStore.projects;
		else
			return getAllProjectsWithError();
	}
	
	public List<Project> getAllProjectsWithError() {
		throw new ProjectException("error reading projectlist");
	}
}
