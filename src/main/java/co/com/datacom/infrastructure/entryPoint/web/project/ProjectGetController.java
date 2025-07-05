package co.com.datacom.infrastructure.entryPoint.web.project;

import co.com.datacom.domain.usecase.project.SearchProjectUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.project.dto.ProjectResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.project.mapper.ProjectResponseDTOMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectGetController {
    private final SearchProjectUseCase searchProjectUseCase;
    private final ResponseWriter writer;

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<ProjectResponseDTO>>> index(){
        List<ProjectResponseDTO> projects = searchProjectUseCase.all().stream()
                .map(ProjectResponseDTOMapper::toDTO)
                .collect(Collectors.toList());
        return writer.http200("Consulta exitosa!!", projects);
    }
}
