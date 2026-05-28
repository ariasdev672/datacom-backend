package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.mappers;

import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyPlans;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.dto.SupplyOrderDto;


public class SupplyOrderMapper {
  public static SupplyPlans mapperSupplyOrderEntities(SupplyOrderDto orderDto){
    return new SupplyPlans(
        orderDto.getUuid(),
        orderDto.isActive(),
        orderDto.getCreatedAt(),
        orderDto.getCreatedBy(),
        orderDto.getDescription(),
        orderDto.getEndDate(),
        orderDto.getOwnerId(),
        orderDto.getStartDate(),
        orderDto.getStatus(),
        orderDto.getYear()
        );
  }

  public static SupplyOrderDto mapperSupplyOrderDto(SupplyPlans supplyPlans){
    return new SupplyOrderDto(
       supplyPlans.getId(),
        supplyPlans.isActive(),
        supplyPlans.getCreatedAt(),
        supplyPlans.getCreatedBy(),
        supplyPlans.getDescription(),
        supplyPlans.getEndDate(),
        supplyPlans.getName(),
        supplyPlans.getOwnerId(),
        supplyPlans.getStartDate(),
        supplyPlans.getStatus(),
        supplyPlans.getYear()
    );
  }
}
