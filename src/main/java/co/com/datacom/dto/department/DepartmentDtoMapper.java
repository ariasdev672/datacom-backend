package co.com.datacom.dto.department;

import co.com.datacom.domain.models.department.Area;
import co.com.datacom.domain.models.department.Department;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.stream.Collectors;

@Component
public class DepartmentDtoMapper {

    public Department toDomain(CreateDepartmentDto dto) {
        Department department = Department.builder()
                .name(dto.getName())
                .code(dto.getCode())
                .description(dto.getDescription())
                .status(dto.getStatus())
                .build();
        
        if (dto.getAreas() != null) {
            dto.getAreas().forEach(a -> department.addArea(toAreaDomain(a)));
        }
        
        return department;
    }

    public DepartmentResponseDto toResponse(Department domain) {
        return DepartmentResponseDto.builder()
                .id(domain.getId())
                .name(domain.getName())
                .code(domain.getCode())
                .description(domain.getDescription())
                .status(domain.getStatus())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .areas(domain.getAreas() != null
                        ? domain.getAreas().stream().map(this::toAreaDto).collect(Collectors.toList())
                        : Collections.emptyList())
                .build();
    }

    public Area toAreaDomain(AreaDto dto) {
        return Area.builder()
                .id(dto.getId())
                .name(dto.getName())
                .manager(dto.getManager())
                .description(dto.getDescription())
                .status(dto.getStatus())
                .build();
    }

    public AreaDto toAreaDto(Area area) {
        return AreaDto.builder()
                .id(area.getId())
                .name(area.getName())
                .manager(area.getManager())
                .description(area.getDescription())
                .status(area.getStatus())
                .departmentId(area.getDepartment() != null ? area.getDepartment().getId() : null)
                .createdAt(area.getCreatedAt())
                .updatedAt(area.getUpdatedAt())
                .build();
    }
}
