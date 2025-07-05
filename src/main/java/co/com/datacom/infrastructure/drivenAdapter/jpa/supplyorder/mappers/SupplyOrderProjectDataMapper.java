package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.mappers;

import co.com.datacom.domain.models.supplyorder.SupplyOrderProject;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderProjectData;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderProjectDataMapper {
    public static SupplyOrderProjectData toData(SupplyOrderProject supplyOrderProject){
        if(supplyOrderProject == null){
            return null;
        }
        return SupplyOrderProjectData.builder()
                .id(supplyOrderProject.getId())
                .projectId(supplyOrderProject.getProjectId())
                .percentage(supplyOrderProject.getPercentage())
                .build();
    }

    public static SupplyOrderProject toEntity(SupplyOrderProjectData supplyOrderProjectData){
        if(supplyOrderProjectData == null){
            return null;
        }
        return SupplyOrderProject.builder()
                .id(supplyOrderProjectData.getId())
                .projectId(supplyOrderProjectData.getProjectId())
                .percentage(supplyOrderProjectData.getPercentage())
                .build();
    }
}
