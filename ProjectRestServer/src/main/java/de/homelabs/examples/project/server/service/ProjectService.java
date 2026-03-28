package de.homelabs.examples.project.server.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

import org.hibernate.exception.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;
import org.springframework.stereotype.Service;

import de.homelabs.examples.project.server.domain.ProjectEntity;
import de.homelabs.examples.project.server.domain.ProjectException;
import de.homelabs.examples.project.server.domain.ProjectRepository;
import de.homelabs.examples.project.server.domain.ProjectRequest;
import de.homelabs.examples.project.server.domain.ProjectResponse;

@Service
public class ProjectService {
	private final Logger logger = LoggerFactory.getLogger(ProjectService.class);
	private final ProjectRepository projectRepository;
	
	public ProjectService(ProjectRepository projectRepository) {
		this.projectRepository = projectRepository;
	}
	
	public List<ProjectResponse> getAllProjects() {
		//simulate errors
		/*if (new Random().nextBoolean()) 
			return getAllProjectsWithError();*/
		
		Iterable<ProjectEntity> iProjects = projectRepository.findAll(Sort.by(Order.asc("name")));
		List<ProjectResponse> projects = new ArrayList<ProjectResponse>();
		return convertProjectEntityToDTO(projects, iProjects);
	}
	
	public List<ProjectResponse> getAllProjectsWithError() {
		throw new ProjectException("error reading projectlist");
	}
	
	public UUID createProject(ProjectRequest project) {
		//save entity and return the UUID
		logger.info("to save: {},{}",project.name(),project.status());
		
		ProjectEntity en = new ProjectEntity(project.name(), project.status());
				
		try {
			return projectRepository.save(en).id;
		} catch (Exception e) {
			if (e.getCause().getClass().isAssignableFrom(ConstraintViolationException.class)) {
				throw new ProjectException("cannot create project, duplicate entry or field");
			} else {
				throw new ProjectException("cannot create project, unknown error");
			}
		}
	}
	
	private List<ProjectResponse> convertProjectEntityToDTO(List<ProjectResponse> projects, Iterable<ProjectEntity> iProjects) throws ProjectException {
			
		if (iProjects == null)
			throw new ProjectException("cannot convert project list, no db entity found!");
		if (projects == null)
			throw new ProjectException("cannot convert project list, project list dto not set!");
		
		//to stream or not to stream
		//List<ProjectEntity> pp = StreamSupport.stream(projects.spliterator(), false).toList());
		
		iProjects.forEach(new Consumer<ProjectEntity>() {
			@Override
			public void accept(ProjectEntity e) {
				projects.add(new ProjectResponse(e.id, e.name, e.status));
			}
		});
		
		return projects;
	}
	
}
