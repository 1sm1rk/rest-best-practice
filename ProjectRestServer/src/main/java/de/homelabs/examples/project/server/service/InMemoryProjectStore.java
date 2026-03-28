package de.homelabs.examples.project.server.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import de.homelabs.examples.project.server.domain.Project;
import de.homelabs.examples.project.server.domain.ProjectStatus;

@Component
public class InMemoryProjectStore {

	public List<Project> projects = new ArrayList<Project>();
	
	public InMemoryProjectStore() {
		//initialize a couple of projects to test
		projects.add(new Project("First Project", ProjectStatus.EXECUTION));
		projects.add(new Project("Second Project", ProjectStatus.PLANNING));
		projects.add(new Project("Third Project", ProjectStatus.INITIATION));
	}
	
	public Project createProject(String projectName) {
		Project project = new Project(projectName, ProjectStatus.INITIATION);
		projects.add(project);

		return project;
	}
}
