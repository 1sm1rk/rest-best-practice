package de.homelabs.examples.project.server.domain;

import java.util.UUID;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends PagingAndSortingRepository<ProjectEntity, UUID>, CrudRepository<ProjectEntity, UUID> {

}
