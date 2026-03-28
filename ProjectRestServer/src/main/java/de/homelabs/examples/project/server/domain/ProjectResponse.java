package de.homelabs.examples.project.server.domain;

import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/// # Project Entity
/// 
/// This record represents a project object in the application.  
/// 
/// **Attributes:**
/// 
/// @param id : project id
/// @param name : the name of the project
/// @param status : project status @see {@link ProjectStatus}
/// 
public record ProjectResponse(
		@Schema(name="id", example="33a85f64-5717-4562-b3fc-2c963f66afa6")
		@NotNull UUID id, 
		
		@NotNull
		@Size(min=3, max=200)
		String name, 
		
		@NotNull
		ProjectStatus status
		) {
	
	public ProjectResponse(String name, ProjectStatus status) {
		this(UUID.randomUUID(), name, status);
	}
}
