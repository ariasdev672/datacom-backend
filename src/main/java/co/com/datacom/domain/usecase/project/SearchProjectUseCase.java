package co.com.datacom.domain.usecase.project;

import co.com.datacom.domain.models.project.Project;
import co.com.datacom.domain.models.project.gateway.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RequiredArgsConstructor
public class SearchProjectUseCase {
    private final ProjectRepository projectRepository;
    private static final Logger log = LoggerFactory.getLogger(SearchProjectUseCase.class);

    public List<Project> all(){
        log.info("Buscando todos los proyectos");
        List<Project> projects = projectRepository.findAll();
        log.info("Proyectos encontrados: {}", projects.size());
        return projects;
    }
}
