package de.homelabs.examples.project.server.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class OpenAPIConfiguration {
	
	@Bean
	OpenAPI defineOpenAPI() {
		Server server = new Server();
		server.setUrl("http://localhost:8080");
		server.description("my development system");
		
		Contact myContact = new Contact(); 
		myContact.setName("Dirk Mueller");
		myContact.setEmail("smirk.mueller@gmail.com");
		
		Info information = new Info()
				.title("Project Management API from the homelabs project")
				.version("0.0.1")
				.description("This API exposes endpoints to manage projects.")
				.contact(myContact);
		
		return new OpenAPI().info(information).servers(List.of(server));

	}

}
