package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.mappers;

import co.com.datacom.domain.models.supplyorder.SupplyOrderDetail;
import co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data.SupplyOrderDetailData;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SupplyOrderDetailDataMapper {

    public static SupplyOrderDetailData toData(SupplyOrderDetail supplyOrderDetail){
        if(supplyOrderDetail == null){
            return null;
        }
        return SupplyOrderDetailData.builder()
                .id(supplyOrderDetail.getId())
                .productName(supplyOrderDetail.getProductName())
                .unit(supplyOrderDetail.getUnit())
                .quantity(supplyOrderDetail.getQuantity())
                .unitPrice(supplyOrderDetail.getUnitPrice())
                .build();
    }

    public static SupplyOrderDetail toEntity(SupplyOrderDetailData supplyOrderDetailData){
        if(supplyOrderDetailData == null){
            return null;
        }
        return SupplyOrderDetail.builder()
                .id(supplyOrderDetailData.getId())
                .productName(supplyOrderDetailData.getProductName())
                .unit(supplyOrderDetailData.getUnit())
                .quantity(supplyOrderDetailData.getQuantity())
                .unitPrice(supplyOrderDetailData.getUnitPrice())
                .build();
    }
}
