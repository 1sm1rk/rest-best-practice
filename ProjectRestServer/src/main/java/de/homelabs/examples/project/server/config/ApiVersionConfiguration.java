package de.homelabs.examples.project.server.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebMvc
public class ApiVersionConfiguration implements WebMvcConfigurer {
	@Override
	public void configureApiVersioning(ApiVersionConfigurer configurer) {
		configurer
			.setVersionRequired(true)
			.useRequestHeader("X-API-VERSION")
			.usePathSegment(1);	//Just for Testing!
	}
}