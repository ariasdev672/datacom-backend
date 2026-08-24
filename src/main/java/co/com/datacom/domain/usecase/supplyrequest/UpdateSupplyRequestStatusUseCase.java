package co.com.datacom.domain.usecase.supplyrequest;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.supplyrequest.SupplyRequest;
import co.com.datacom.domain.models.supplyrequest.SupplyRequestProject;
import co.com.datacom.domain.models.supplyrequest.gateway.SupplyRequestRepository;
import co.com.datacom.domain.models.rubros.Rubro;
import co.com.datacom.repository.IRubroRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
public class UpdateSupplyRequestStatusUseCase {
    private static final Logger log = LoggerFactory.getLogger(UpdateSupplyRequestStatusUseCase.class);
    private final SupplyRequestRepository repository;
    private final IRubroRepository rubroRepository;

    public SupplyRequest execute(String id, String newStatus, List<String> encargados) {
        log.info("Actualizando estado de Solicitud de Abastecimiento {} a {} con {} encargados", id, newStatus, 
                encargados != null ? encargados.size() : 0);
        
        SupplyRequest request = repository.findById(id)
                .orElseThrow(() -> BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build());
        
        String previousStatus = request.getEstado();
        request.setEstado(newStatus);
        if (encargados != null) {
            request.setEncargados(encargados);
        }
        request.addHistory(newStatus, "Cambio de estado en el proceso de aprobación.");
        
        SupplyRequest saved = repository.save(request);
        
        if ("ACEPTADO".equals(newStatus) && !"ACEPTADO".equals(previousStatus)) {
            actualizarPresupuestoRubros(saved);
        }
        
        return saved;
    }

    public SupplyRequest executeReturn(String id, String nota) {
        log.info("Devolviendo Solicitud de Abastecimiento {} con nota: {}", id, nota);
        
        SupplyRequest request = repository.findById(id)
                .orElseThrow(() -> BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build());
        
        request.devolver(nota);
        return repository.save(request);
    }

    private void actualizarPresupuestoRubros(SupplyRequest request) {
        List<SupplyRequestProject> proyectos = request.getProyectos();
        if (proyectos == null || proyectos.isEmpty()) {
            log.info("No hay proyectos para actualizar presupuesto de rubros");
            return;
        }

        for (SupplyRequestProject proyecto : proyectos) {
            String rubroId = proyecto.getItemId();
            Double porcentaje = proyecto.getPorcentaje();

            if (rubroId == null || rubroId.isBlank() || porcentaje == null || porcentaje <= 0) {
                log.warn("Proyecto sin rubro válido o porcentaje inválido, saltando: {}", proyecto.getId());
                continue;
            }

            rubroRepository.findById(rubroId).ifPresentOrElse(rubro -> {
                BigDecimal montoUsado = rubro.getTotalBudget()
                        .multiply(BigDecimal.valueOf(porcentaje))
                        .divide(BigDecimal.valueOf(100), BigDecimal.ROUND_HALF_UP);

                BigDecimal nuevoUsado = rubro.getUsedBudget().add(montoUsado);
                rubro.setUsedBudget(nuevoUsado);
                rubroRepository.save(rubro);

                log.info("Rubro '{}' actualizado: usedBudget {} -> {} (monto de esta solicitud: {})",
                        rubro.getName(),
                        rubro.getUsedBudget().subtract(montoUsado),
                        nuevoUsado,
                        montoUsado);
            }, () -> {
                log.warn("No se encontró rubro con ID '{}' para actualizar presupuesto", rubroId);
            });
        }
    }
}
