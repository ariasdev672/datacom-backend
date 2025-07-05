package co.com.datacom.infrastructure.drivenAdapter.jpa.projects.adapters;

import co.com.datacom.domain.models.project.Project;
import co.com.datacom.domain.models.project.gateway.ProjectRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.projects.ProjectDataRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.projects.mapper.ProjectDataMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ProjectDataRepositoryAdapter implements ProjectRepository {

    private final ProjectDataRepository repository;

    public ProjectDataRepositoryAdapter(ProjectDataRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Project> findById(String id) {
        return repository.findById(id).map(ProjectDataMapper::toEntity);
    }

    @Override
    public List<Project> findAll() {
        return repository.findAll().stream()
                .map(ProjectDataMapper::toEntity)
                .collect(Collectors.toList());
    }
}
