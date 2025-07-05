package co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper;

import co.com.datacom.domain.models.supplyorder.SupplyOrderDetail;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderDetailDTO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderDetailDTOMapper {
    public  static SupplyOrderDetail toEntity(SupplyOrderDetailDTO dto){
        if(dto == null){
            return null;
        }
        return SupplyOrderDetail.builder()
                .id(dto.getId())
                .productName(dto.getProductName())
                .quantity(dto.getQuantity())
                .unit(dto.getUnit())
                .unitPrice(dto.getUnitPrice())
                .build();
    }

    public static SupplyOrderDetailDTO toDTO(SupplyOrderDetail detail){
        if(detail == null){
            return null;
        }
        return SupplyOrderDetailDTO.builder()
                .id(detail.getId())
                .productName(detail.getProductName())
                .quantity(detail.getQuantity())
                .unit(detail.getUnit())
                .unitPrice(detail.getUnitPrice())
                .build();
    }

    public static List<SupplyOrderDetailDTO> toDTOList(List<SupplyOrderDetail> details){
        if(details == null){
            return null;
        }
        return details.stream()
                .map(SupplyOrderDetailDTOMapper::toDTO)
                .collect(Collectors.toList());
    }
}
