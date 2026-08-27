package co.com.datacom.infrastructure.entryPoint.web.terceros;

import co.com.datacom.domain.models.terceros.TerceroDomain;
import co.com.datacom.domain.usecase.terceros.DeleteTerceroUseCase;
import co.com.datacom.domain.usecase.terceros.GetTerceroByIdUseCase;
import co.com.datacom.domain.usecase.terceros.GetTercerosUseCase;
import co.com.datacom.domain.usecase.terceros.RegisterMassiveTercerosUseCase;
import co.com.datacom.domain.usecase.terceros.RegisterTerceroUseCase;
import co.com.datacom.infrastructure.entryPoint.web.config.ResponseWriter;
import co.com.datacom.infrastructure.entryPoint.web.config.dto.ResponseDTO;
import co.com.datacom.infrastructure.entryPoint.web.terceros.dto.TerceroRegistroDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/api/v1/terceros")
@RequiredArgsConstructor
public class TerceroController {

    private final RegisterTerceroUseCase registerTerceroUseCase;
    private final RegisterMassiveTercerosUseCase registerMassiveTercerosUseCase;
    private final GetTercerosUseCase getTercerosUseCase;
    private final GetTerceroByIdUseCase getTerceroByIdUseCase;
    private final DeleteTerceroUseCase deleteTerceroUseCase;
    private final ResponseWriter writer;

    @SuppressWarnings("unchecked")
    @PostMapping()
    public ResponseEntity<ResponseDTO<?>> registrar(@RequestBody com.fasterxml.jackson.databind.JsonNode node) {
        if (node.isArray()) {
            log.info("Procesando registro masivo de {} terceros", node.size());
            java.util.List<TerceroRegistroDTO> dtos = new java.util.ArrayList<>();
            ObjectMapper mapper = new ObjectMapper();
            for (com.fasterxml.jackson.databind.JsonNode item : node) {
                dtos.add(mapper.convertValue(item, TerceroRegistroDTO.class));
            }
            
            java.util.List<TerceroDomain> domainList = dtos.stream()
                    .map(this::mapToDomain)
                    .collect(java.util.stream.Collectors.toList());
            
            java.util.List<TerceroDomain> savedList = registerMassiveTercerosUseCase.execute(domainList);
            log.info("Registro masivo completado exitosamente");
            return (ResponseEntity<ResponseDTO<?>>) (ResponseEntity<?>) writer.http200("Terceros registrados masivamente", savedList);
        } else {
            ObjectMapper mapper = new ObjectMapper();
            TerceroRegistroDTO dto = mapper.convertValue(node, TerceroRegistroDTO.class);
            try {
                log.info("Procesando registro individual de tercero");
                TerceroDomain domain = mapToDomain(dto);
                TerceroDomain saved = registerTerceroUseCase.execute(domain);
                log.info("Tercero registrado exitosamente con ID: {}", saved.getId());
                return (ResponseEntity<ResponseDTO<?>>) (ResponseEntity<?>) writer.http200("Tercero registrado exitosamente", saved);
            } catch(Exception e){
                log.error("Error registrado tercero: {}", dto.getIdentificacion(), e);
                return (ResponseEntity<ResponseDTO<?>>) (ResponseEntity<?>) writer.http500("Error interno al registrar el tercero", java.util.Collections.emptyList());
            }
        }
    }

    /**
     * Mapea el DTO de registro al modelo de dominio.
     * Soporta tanto la estructura nueva (stepper 6 pasos) como la estructura legacy (4 pasos).
     */
    private TerceroDomain mapToDomain(TerceroRegistroDTO dto) {
        TerceroDomain.TerceroDomainBuilder builder = TerceroDomain.builder()
                .id(dto.getId() == null ? UUID.randomUUID().toString() : dto.getId())
                .tipoTercero(dto.getTipoTercero())
                .estado(dto.getEstado())
                .observaciones(dto.getObservaciones());

        // Identificación
        if (dto.getIdentificacion() != null) {
            builder.tipoDocumento(dto.getIdentificacion().getTipoDocumento())
                   .identificacion(dto.getIdentificacion().getNumeroDocumento());
        }

        // Información Básica (nueva estructura incluye dirección, ciudad, etc.)
        if (dto.getInformacionBasica() != null) {
            builder.razonSocial(dto.getInformacionBasica().getRazonSocial())
                   .nombreComercial(dto.getInformacionBasica().getNombreComercial())
                   .nombres(dto.getInformacionBasica().getNombres())
                   .apellidos(dto.getInformacionBasica().getApellidos())
                   .representanteLegal(dto.getInformacionBasica().getRepresentanteLegal());
            // Si la nueva estructura tiene dirección en informacionBasica
            if (dto.getInformacionBasica().getDireccion() != null) {
                builder.direccion(dto.getInformacionBasica().getDireccion());
            }
            if (dto.getInformacionBasica().getCiudad() != null) {
                builder.ciudad(dto.getInformacionBasica().getCiudad());
            }
            if (dto.getInformacionBasica().getDepartamento() != null) {
                builder.departamento(dto.getInformacionBasica().getDepartamento());
            }
            if (dto.getInformacionBasica().getTelefono() != null) {
                builder.telefono(dto.getInformacionBasica().getTelefono());
            }
            if (dto.getInformacionBasica().getEmail() != null) {
                builder.email(dto.getInformacionBasica().getEmail());
            }
        }

        // Contacto (legacy structure) — solo si no se seteó ya desde informacionBasica
        if (dto.getContacto() != null) {
            if (dto.getContacto().getTelefono() != null) builder.telefono(dto.getContacto().getTelefono());
            if (dto.getContacto().getEmail() != null) builder.email(dto.getContacto().getEmail());
            if (dto.getContacto().getDireccion() != null) builder.direccion(dto.getContacto().getDireccion());
            if (dto.getContacto().getCiudad() != null) builder.ciudad(dto.getContacto().getCiudad());
            if (dto.getContacto().getDepartamento() != null) builder.departamento(dto.getContacto().getDepartamento());
            if (dto.getContacto().getPais() != null) builder.pais(dto.getContacto().getPais());
        }

        // Tributario (nueva estructura)
        if (dto.getTributario() != null) {
            builder.rut(dto.getTributario().getRut())
                   .regimen(dto.getTributario().getRegimen())
                   .actividadEconomica(dto.getTributario().getActividadEconomica());
        }

        // Legacy: InformacionTributaria
        if (dto.getInformacionTributaria() != null) {
            if (dto.getTributario() == null || dto.getTributario().getRegimen() == null) {
                builder.regimen(dto.getInformacionTributaria().getRegimen());
            }
            builder.responsabilidades(dto.getInformacionTributaria().getResponsabilidades() != null
                    ? String.join(",", dto.getInformacionTributaria().getResponsabilidades())
                    : "")
                   .agenteRetenedor(dto.getInformacionTributaria().getAgenteRetenedor());
        }

        // Financiero (nueva estructura)
        if (dto.getFinanciero() != null) {
            builder.ingresos(dto.getFinanciero().getIngresos())
                   .activos(dto.getFinanciero().getActivos())
                   .pasivos(dto.getFinanciero().getPasivos());
        }

        // Bancario (nueva estructura)
        if (dto.getBancario() != null) {
            builder.banco(dto.getBancario().getBanco())
                   .tipoCuenta(dto.getBancario().getTipoCuenta())
                   .numeroCuenta(dto.getBancario().getNumeroCuenta());
        }

        // Legacy: InformacionFinanciera (bancario legacy)
        if (dto.getInformacionFinanciera() != null) {
            if (dto.getBancario() == null || dto.getBancario().getBanco() == null) {
                builder.banco(dto.getInformacionFinanciera().getBanco())
                       .tipoCuenta(dto.getInformacionFinanciera().getTipoCuenta())
                       .numeroCuenta(dto.getInformacionFinanciera().getNumeroCuenta())
                       .titularCuenta(dto.getInformacionFinanciera().getTitularCuenta());
            }
        }

        // Representante Legal
        if (dto.getRepresentanteLegal() != null) {
            builder.representanteLegalNombre(dto.getRepresentanteLegal().getNombre())
                   .aceptacionPoliticas(dto.getRepresentanteLegal().getAceptacionPoliticas())
                   .firma(dto.getRepresentanteLegal().getFirma());
        }

        // Forma de pago (condiciones comerciales)
        if (dto.getFormaPago() != null) {
            TerceroRegistroDTO.FormaPago fp = dto.getFormaPago();
            builder.formaPagoTipo(fp.getTipoFormaPago())
                   .diasCredito(fp.getDiasCredito())
                   .numeroCuotas(fp.getNumeroCuotas())
                   .mesesPlazo(fp.getMesesPlazo());
            if (fp.getMesesPago() != null && !fp.getMesesPago().isEmpty()) {
                builder.mesesPago(fp.getMesesPago().stream()
                        .map(String::valueOf)
                        .collect(Collectors.joining(",")));
            }
        }

        return builder.build();
    }

    @GetMapping(value = {"", "/"}, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<?>> listar() {
        log.info("Consultando lista de terceros...");
        var list = getTercerosUseCase.execute();
        log.info("Se encontraron {} terceros", list.size());
        return (ResponseEntity<ResponseDTO<?>>) (ResponseEntity<?>) writer.http200("Proveedores listados", list);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDTO<?>> getById(@PathVariable String id) {
        log.info("Consultando tercero por ID: {}", id);
        var tercero = getTerceroByIdUseCase.execute(id);
        return (ResponseEntity<ResponseDTO<?>>) (ResponseEntity<?>) writer.http200("Tercero encontrado", tercero);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<ResponseDTO<?>> eliminar(@PathVariable String id) {
        deleteTerceroUseCase.execute(id);
        return (ResponseEntity<ResponseDTO<?>>) (ResponseEntity<?>) writer.http200("Proveedor eliminado con éxito", id);
    }
}