package co.com.datacom.cotizacion.application.service;

import co.com.datacom.cotizacion.application.dto.*;
import co.com.datacom.cotizacion.domain.model.*;
import co.com.datacom.cotizacion.infrastructure.repository.CotizacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CotizacionService {

    private final CotizacionRepository repository;

    @Transactional
    public CotizacionResponseDto create(CreateCotizacionDto dto) {
        if (repository.existsByCodigo(dto.getCodigo())) {
            throw new RuntimeException("Código de cotización ya existe: " + dto.getCodigo());
        }

        Cotizacion cotizacion = Cotizacion.builder()
                .codigo(dto.getCodigo())
                .titulo(dto.getTitulo())
                .fechaCotizacion(dto.getFechaCotizacion())
                .formaPago(dto.getFormaPago())
                .plazoDias(dto.getPlazoDias())
                .descripcionPago(dto.getDescripcionPago())
                .observaciones(dto.getObservaciones())
                .status(CotizacionStatus.BORRADOR)
                .build();

        // Mapear proveedores
        Map<String, Proveedor> proveedoresMap = new HashMap<>();
        for (CreateCotizacionDto.ProveedorDto pDto : dto.getProveedores()) {
            Proveedor proveedor = Proveedor.builder()
                    .nombre(pDto.getNombre())
                    .nit(pDto.getNit())
                    .email(pDto.getEmail())
                    .telefono(pDto.getTelefono())
                    .cotizacion(cotizacion)
                    .build();
            cotizacion.getProveedores().add(proveedor);
            proveedoresMap.put(pDto.getNit(), proveedor);
        }

        // Mapear items
        for (CreateCotizacionDto.ItemDto iDto : dto.getItems()) {
            Proveedor proveedor = proveedoresMap.get(iDto.getProveedorNit());
            if (proveedor == null) {
                throw new RuntimeException("Proveedor con NIT " + iDto.getProveedorNit() + " no encontrado en la lista");
            }

            ItemCotizacion item = ItemCotizacion.builder()
                    .nombreProducto(iDto.getNombreProducto())
                    .cantidad(iDto.getCantidad())
                    .unidad(iDto.getUnidad())
                    .valorUnitario(iDto.getValorUnitario())
                    .proveedor(proveedor)
                    .cotizacion(cotizacion)
                    .build();
            cotizacion.getItems().add(item);
        }

        Cotizacion saved = repository.save(cotizacion);
        return mapToResponse(saved);
    }

    public List<CotizacionResponseDto> findAll() {
        return repository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public CotizacionResponseDto findById(UUID id) {
        return repository.findById(id).map(this::mapToResponse)
                .orElseThrow(() -> new RuntimeException("Cotización no encontrada"));
    }

    @Transactional
    public void setGanador(UUID id, UUID proveedorId) {
        Cotizacion cotizacion = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cotización no encontrada"));
        
        cotizacion.setProveedorGanadorId(proveedorId);
        repository.save(cotizacion);
    }

    @Transactional
    public void updateStatus(UUID id, CotizacionStatus status) {
        Cotizacion cotizacion = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cotización no encontrada"));
        cotizacion.setStatus(status);
        repository.save(cotizacion);
    }

    public ComparativoDto getComparativo(UUID id) {
        Cotizacion cotizacion = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cotización no encontrada"));

        List<String> productos = cotizacion.getItems().stream()
                .map(ItemCotizacion::getNombreProducto)
                .distinct()
                .collect(Collectors.toList());

        List<ComparativoDto.ProveedorInfo> provInfos = cotizacion.getProveedores().stream()
                .map(p -> ComparativoDto.ProveedorInfo.builder()
                        .id(p.getIdProveedor())
                        .nombre(p.getNombre())
                        .build())
                .collect(Collectors.toList());

        List<ComparativoDto.ProductoMatriz> matriz = productos.stream().map(prod -> {
            List<ItemCotizacion> ofertas = cotizacion.getItems().stream()
                    .filter(i -> i.getNombreProducto().equals(prod))
                    .collect(Collectors.toList());

            BigDecimal minPrecio = ofertas.stream()
                    .map(ItemCotizacion::getValorUnitario)
                    .min(Comparator.naturalOrder())
                    .orElse(BigDecimal.ZERO);

            BigDecimal maxPrecio = ofertas.stream()
                    .map(ItemCotizacion::getValorUnitario)
                    .max(Comparator.naturalOrder())
                    .orElse(BigDecimal.ZERO);

            List<ComparativoDto.PrecioProveedorDto> precios = provInfos.stream().map(pInfo -> {
                ItemCotizacion item = ofertas.stream()
                        .filter(o -> o.getProveedor().getIdProveedor().equals(pInfo.getId()))
                        .findFirst()
                        .orElse(null);

                if (item == null) return null;

                return ComparativoDto.PrecioProveedorDto.builder()
                        .proveedorId(pInfo.getId())
                        .valorUnitario(item.getValorUnitario())
                        .valorTotal(item.getValorTotal())
                        .esMenor(item.getValorUnitario().compareTo(minPrecio) == 0)
                        .esMayor(item.getValorUnitario().compareTo(maxPrecio) == 0)
                        .build();
            }).filter(Objects::nonNull).collect(Collectors.toList());

            return ComparativoDto.ProductoMatriz.builder()
                    .producto(prod)
                    .precios(precios)
                    .build();
        }).collect(Collectors.toList());

        return ComparativoDto.builder()
                .productos(productos)
                .proveedores(provInfos)
                .matriz(matriz)
                .build();
    }

    private CotizacionResponseDto mapToResponse(Cotizacion entity) {
        return CotizacionResponseDto.builder()
                .idCotizacion(entity.getIdCotizacion())
                .codigo(entity.getCodigo())
                .titulo(entity.getTitulo())
                .fechaCotizacion(entity.getFechaCotizacion())
                .status(entity.getStatus())
                .formaPago(entity.getFormaPago())
                .plazoDias(entity.getPlazoDias())
                .descripcionPago(entity.getDescripcionPago())
                .observaciones(entity.getObservaciones())
                .proveedorGanadorId(entity.getProveedorGanadorId())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .proveedores(entity.getProveedores().stream()
                        .map(p -> CotizacionResponseDto.ProveedorResp.builder()
                                .idProveedor(p.getIdProveedor())
                                .nombre(p.getNombre())
                                .nit(p.getNit())
                                .email(p.getEmail())
                                .telefono(p.getTelefono())
                                .build())
                        .collect(Collectors.toList()))
                .items(entity.getItems().stream()
                        .map(i -> CotizacionResponseDto.ItemResp.builder()
                                .idItem(i.getIdItem())
                                .nombreProducto(i.getNombreProducto())
                                .cantidad(i.getCantidad())
                                .unidad(i.getUnidad())
                                .valorUnitario(i.getValorUnitario())
                                .valorTotal(i.getValorTotal())
                                .esGanador(i.isEsGanador())
                                .idProveedor(i.getProveedor().getIdProveedor())
                                .build())
                        .collect(Collectors.toList()))
                .build();
    }
}
