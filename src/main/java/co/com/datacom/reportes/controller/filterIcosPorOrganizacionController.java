package co.com.datacom.reportes.controller;

import co.com.datacom.reportes.dto.FilterIcosPorOrganizacionDTO;
import co.com.datacom.reportes.service.FilterIcosPorOrganizacion;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
public class filterIcosPorOrganizacionController {
    private FilterIcosPorOrganizacion service;

    public filterIcosPorOrganizacionController(FilterIcosPorOrganizacion service) {
        this.service = service;
    }

    @PostMapping(value = "/icos-por-organizacion")
    public ResponseEntity<?> index(@RequestBody FilterIcosPorOrganizacionDTO filtros) throws Exception {
        log.info("Filtros: " + filtros);
        return ResponseEntity.ok().body(this.service.filter(filtros));
    }
}
