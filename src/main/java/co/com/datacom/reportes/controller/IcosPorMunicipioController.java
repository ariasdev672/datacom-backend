package co.com.datacom.reportes.controller;

import co.com.datacom.reportes.clases.RadarResponse;
import co.com.datacom.reportes.dto.IcoRadarDTO;
import co.com.datacom.reportes.service.IcoPorMunicipioServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping
public class IcosPorMunicipioController {

    @Autowired
    private IcoPorMunicipioServiceImpl service;

    @GetMapping(value ="/icos-por-municipio-radar/{id}/{estudio}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> icosPorMunicipioRadar(@PathVariable("id") Long id, @PathVariable("estudio") Long tipoEstudioID) throws Exception {
        log.info("DepartamentoID: " + id + " EstudioID: " + tipoEstudioID);
        RadarResponse response = this.service.icosPorMunicipioRadar(id, tipoEstudioID);
        return ResponseEntity.ok().body(response);
    }
}
