package co.com.datacom.domain.usecase.requisicion;

import co.com.datacom.domain.models.requisicion.Requisicion;
import co.com.datacom.domain.models.requisicion.gateway.RequisicionRepository;
import co.com.datacom.exceptions.NotFoundException;
import lombok.RequiredArgsConstructor;

/**
 * Updates identification/general fields (Paso 1 and 3 of the form).
 * Only allowed if the requisicion is not already processed (e.g. BORRADOR).
 */
@RequiredArgsConstructor
public class UpdateRequisicionUseCase {

    private final RequisicionRepository repository;

    public Requisicion execute(String id, Requisicion updateData) {
        Requisicion existing = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Requisición no encontrada: " + id));

        // Update step 1 (Identification) & step 3 (Justification)
        existing.setProyecto(updateData.getProyecto());
        existing.setLineaAccion(updateData.getLineaAccion());
        existing.setMandato(updateData.getMandato());
        existing.setMunicipio(updateData.getMunicipio());
        existing.setFechaSolicitud(updateData.getFechaSolicitud());
        existing.setLugarEntrega(updateData.getLugarEntrega());
        existing.setFechaEntrega(updateData.getFechaEntrega());
        existing.setSolicitante(updateData.getSolicitante());
        existing.setJustificacion(updateData.getJustificacion());
        existing.setRecomendaciones(updateData.getRecomendaciones());

        return repository.save(existing);
    }
}
