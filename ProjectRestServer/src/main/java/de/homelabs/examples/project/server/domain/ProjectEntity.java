package de.homelabs.examples.project.server.domain;

import java.util.UUID;

import com.fasterxml.uuid.Generators;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "projects")
public class ProjectEntity {

	@Id 
	public UUID id = Generators.timeBasedEpochRandomGenerator().generate();
	public String name;
	public ProjectStatus status;
	
	public ProjectEntity(String name, ProjectStatus status) {
		this.name = name;
		this.status = status;
	}
	
	public ProjectEntity() {}
}
