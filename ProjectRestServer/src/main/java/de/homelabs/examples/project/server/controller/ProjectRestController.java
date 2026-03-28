package de.homelabs.examples.project.server.controller;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.homelabs.examples.project.server.domain.ProjectException;
import de.homelabs.examples.project.server.domain.ProjectRequest;
import de.homelabs.examples.project.server.domain.ProjectResponse;
import de.homelabs.examples.project.server.service.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "projects", description = "functions to handle projects")
@RestController
@RequestMapping("/project")
public class ProjectRestController {
	private final Logger logger = LoggerFactory.getLogger(ProjectRestController.class);
	private final ProjectService projectService;
	
	public ProjectRestController(ProjectService projectService) {
		this.projectService = projectService;
	}
	
	@GetMapping(value = "/projectlist", version="0.0.1")
	@Operation(summary="get a list of all projects")
	public ResponseEntity<List<ProjectResponse>> getAllProjects() {
		return new ResponseEntity<List<ProjectResponse>>(
				projectService.getAllProjects(),
				HttpStatus.OK);
	}
	
	@PostMapping(value = "/project", version = "0.0.1")
	@Operation(summary="create a new project, uuid get generated automatically")
	public ResponseEntity<UUID> createNewProject(@RequestBody ProjectRequest project) {
		return new ResponseEntity<UUID>(
				projectService.createProject(project),
				HttpStatus.OK);
	}
}
