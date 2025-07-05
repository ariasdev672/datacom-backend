package co.com.datacom.infrastructure.drivenAdapter.jpa.projects.mapper;

import co.com.datacom.domain.models.project.Project;
import co.com.datacom.infrastructure.drivenAdapter.jpa.projects.data.ProjectData;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ProjectDataMapper {
    public static Project toEntity(ProjectData projectData) {
        return Project.builder()
                .id(projectData.getId())
                .title(projectData.getTitle())
                .amount(projectData.getAmount())
                .startAt(projectData.getStartAt())
                .endAt(projectData.getEndAt())
                .build();
    }
}
