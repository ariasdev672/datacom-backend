package co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper;

import co.com.datacom.domain.models.supplyorder.SupplyOrderProject;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderProjectDTO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderProjectDTOMapper {
    public static SupplyOrderProject toEntity(SupplyOrderProjectDTO dto){
        if(dto == null){
            return null;
        }
        return SupplyOrderProject.builder()
                .id(dto.getId())
                .projectId(dto.getProjectId())
                .percentage(dto.getPercentage())
                .build();
    }

    public static SupplyOrderProjectDTO toDTO(SupplyOrderProject project){
        if(project == null){
            return null;
        }
        return SupplyOrderProjectDTO.builder()
                .id(project.getId())
                .projectId(project.getProjectId())
                .percentage(project.getPercentage())
                .build();
    }

    public static List<SupplyOrderProjectDTO> toDTOList(List<SupplyOrderProject> projects){
        if(projects == null){
            return null;
        }
        return projects.stream()
                .map(SupplyOrderProjectDTOMapper::toDTO)
                .collect(Collectors.toList());
    }
}
