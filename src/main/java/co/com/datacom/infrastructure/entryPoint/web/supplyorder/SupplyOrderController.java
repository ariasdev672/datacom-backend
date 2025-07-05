package co.com.datacom.infrastructure.entryPoint.web.supplyorder;

import co.com.datacom.domain.models.supplyorder.SupplyOrder;
import co.com.datacom.domain.usecase.supplyorder.CreateSupplyOrderUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersByOwnerUseCase;
import co.com.datacom.domain.usecase.supplyorder.GetSupplyOrdersForApprovalUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.Response;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderRequest;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.dto.SupplyOrderResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper.SupplyOrderRequestMapper;
import co.com.datacom.infrastructure.entryPoint.web.supplyorder.mapper.SupplyOrderResponseDTOMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/supply-order")
@RequiredArgsConstructor
public class SupplyOrderController {
    private final CreateSupplyOrderUseCase createSupplyOrderUseCase;
    private final GetSupplyOrdersByOwnerUseCase getSupplyOrdersByOwnerUseCase;
    private final GetSupplyOrdersForApprovalUseCase getSupplyOrdersForApprovalUseCase;
    private final ResponseWriter writer;

    @PutMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Response> createNew(
            @Valid
            @RequestBody SupplyOrderRequest request,
            @PathVariable("id") String id
    ){
        log.info("Solicitud recibida: {}", request.getId());
        createSupplyOrderUseCase.create(SupplyOrderRequestMapper.toEntity(request));
        return ResponseEntity.ok(
                Response.<String>builder()
                        .timeStamp(LocalDateTime.now())
                        .message("Solicitud registrada con éxito!")
                        .status(HttpStatus.OK)
                        .statusCode(HttpStatus.OK.value())
                        .build()
        );
    }

    @GetMapping(value = "/owner/{ownerUserId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<SupplyOrderResponseDTO>>> getSupplyOrdersByOwner(
            @PathVariable("ownerUserId") String ownerUserId
    ){
        log.info("Consultando solicitudes de abastecimiento para el usuario: {}", ownerUserId);
        List<SupplyOrder> supplyOrders = getSupplyOrdersByOwnerUseCase.execute(ownerUserId);
        List<SupplyOrderResponseDTO> response = SupplyOrderResponseDTOMapper.toDTOList(supplyOrders);
        
        return writer.http200("Solicitudes de abastecimiento obtenidas exitosamente", response);
    }

    @GetMapping(value = "/approver/{approverUserId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<List<SupplyOrderResponseDTO>>> getSupplyOrdersForApproval(
            @PathVariable("approverUserId") String approverUserId
    ){
        log.info("Consultando solicitudes de abastecimiento pendientes de aprobación para el usuario: {}", approverUserId);
        List<SupplyOrder> supplyOrders = getSupplyOrdersForApprovalUseCase.execute(approverUserId);
        List<SupplyOrderResponseDTO> response = SupplyOrderResponseDTOMapper.toDTOList(supplyOrders);
        
        return writer.http200("Solicitudes de abastecimiento pendientes de aprobación obtenidas exitosamente", response);
    }

    @GetMapping(value = "/")
    public ResponseEntity<ResponseDTO<String>> index(){        
        return writer.http200("Endpoint funcional", "Objeto");
    }
}
