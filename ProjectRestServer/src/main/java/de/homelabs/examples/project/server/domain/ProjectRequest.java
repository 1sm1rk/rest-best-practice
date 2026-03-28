package de.homelabs.examples.project.server.domain;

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
public record ProjectRequest(
		@NotNull
		@Size(min=3, max=200)
		String name, 
		
		@NotNull
		ProjectStatus status
		) {
}
