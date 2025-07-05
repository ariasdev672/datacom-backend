package co.com.datacom.infrastructure.entryPoint.web.project.mapper;

import co.com.datacom.domain.models.project.Project;
import co.com.datacom.infrastructure.entryPoint.web.project.dto.ProjectResponseDTO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ProjectResponseDTOMapper {
    public static ProjectResponseDTO toDTO(Project project) {
        return ProjectResponseDTO.builder()
                .id(project.getId())
                .title(project.getTitle())
                .amount(project.getAmount())
                .startAt(project.getStartAt())
                .endAt(project.getEndAt())
                .build();
    }
}
