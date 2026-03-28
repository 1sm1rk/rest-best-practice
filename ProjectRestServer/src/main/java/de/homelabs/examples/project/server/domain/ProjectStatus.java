package de.homelabs.examples.project.server.domain;

/// # Project Status
/// 
/// hold the status of the project which can be one of the following:
/// - Initiation - first phase a project, can be an idea or use case
/// - Planning - second phase before starting the project
/// - Execution - third phase, implementation of the project
/// - Monitoring and Control - we skip this phase
/// - Closure - project has ended 
/// - Cancellation - project has been cancelled 
/// - Stop - project has been stopped for some reason
/// 
/// ## Links
/// - [five stages project management](https://www.nibusinessinfo.co.uk/content/five-stages-project-management)
/// - [project status](https://www.knowledgehut.com/blog/project-management/project-status)
public enum ProjectStatus {
	INITIATION, PLANNING, EXECUTION, CLOSURE, CANCELLATION, STOP
}
