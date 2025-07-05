package co.com.datacom.domain.models.project.gateway;

import co.com.datacom.domain.models.project.Project;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository {
    Optional<Project> findById(String id);
    List<Project> findAll();
}
