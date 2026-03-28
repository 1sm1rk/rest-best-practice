package de.homelabs.examples.project.server.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import de.homelabs.examples.project.server.domain.ProjectResponse;
import de.homelabs.examples.project.server.domain.ProjectStatus;

@Component
public class InMemoryProjectStore {

	public List<ProjectResponse> projects = new ArrayList<ProjectResponse>();
	
	public InMemoryProjectStore() {
		//initialize a couple of projects to test
		projects.add(new ProjectResponse("First Project", ProjectStatus.EXECUTION));
		projects.add(new ProjectResponse("Second Project", ProjectStatus.PLANNING));
		projects.add(new ProjectResponse("Third Project", ProjectStatus.INITIATION));
	}
	
	public ProjectResponse createProject(String projectName) {
		ProjectResponse project = new ProjectResponse(projectName, ProjectStatus.INITIATION);
		projects.add(project);

		return project;
	}
}
