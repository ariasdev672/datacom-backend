package co.com.datacom.infrastructure.drivenAdapter.jpa.projects;

import co.com.datacom.infrastructure.drivenAdapter.jpa.projects.data.ProjectData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectDataRepository extends JpaRepository<ProjectData, String> {
    // Custom query methods can be defined here if needed
}
