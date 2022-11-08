package co.com.datacom.reportes.controller;

import co.com.datacom.reportes.service.PlanTrabajoOrganizacion;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping(value = "/reportes-plan-trabajo")
public class PlanTrabajoOrganizacionController {

    private final PlanTrabajoOrganizacion planTrabajoOrganizacion;

    public PlanTrabajoOrganizacionController(PlanTrabajoOrganizacion planTrabajoOrganizacion) {
        this.planTrabajoOrganizacion = planTrabajoOrganizacion;
    }

    @GetMapping(value = "/organizacion/{id}/")
    public ResponseEntity<?> organizacion(@PathVariable("id") String id) throws Exception {
        log.info("Organizacion: " + id);
        return ResponseEntity.ok().body(this.planTrabajoOrganizacion
                .descargarPlanTrabajoOrganizacionPdf(id));
    }
}
