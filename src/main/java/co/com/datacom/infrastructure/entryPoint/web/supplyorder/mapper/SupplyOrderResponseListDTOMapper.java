package co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderResponseListDTO;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
@NoArgsConstructor(access = lombok.AccessLevel.PRIVATE)
public class SupplyOrderResponseListDTOMapper {

    public static SupplyOrderResponseListDTO toDTO(SupplyOrder supplyOrder) {
        if (supplyOrder == null) {
            return null;
        }

        // Calcular el total de la orden sumando los subtotales de los detalles
        BigDecimal total = supplyOrder.getDetails() == null
                        ? java.math.BigDecimal.ZERO
                        : supplyOrder.getDetails().stream()
                            .map(d -> d.getUnitPrice() != null ? d.getUnitPrice().multiply(BigDecimal.valueOf(d.getQuantity())) : java.math.BigDecimal.ZERO)
                            .reduce(java.math.BigDecimal.ZERO, java.math.BigDecimal::add);

        return SupplyOrderResponseListDTO.builder()
                .id(supplyOrder.getId())
                .code(supplyOrder.getCode())
                .subdireccion(supplyOrder.getSubdireccion())
                .description(supplyOrder.getDescription())
                .ownerUserId(supplyOrder.getOwnerUserId())
                .status(supplyOrder.getState().name())
                .supplyUserId(supplyOrder.getAssignment().getUserId())
                .statusDescription(supplyOrder.getState().getSupplyOrderStatus())
                .deliveryDate(supplyOrder.getShippingAddress().getDeliveryDate())
                .amount(total)
                .build();
    }

    public static List<SupplyOrderResponseListDTO> toDTOList(List<SupplyOrder> supplyOrders) {
        if (supplyOrders == null) {
            return null;
        }
        return supplyOrders.stream()
                .map(SupplyOrderResponseListDTOMapper::toDTO)
                .collect(Collectors.toList());
    }
}
