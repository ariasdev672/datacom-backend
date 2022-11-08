package co.com.datacom.reportes.controller;

import co.com.datacom.reportes.clases.RadarResponse;
import co.com.datacom.reportes.dto.IcoRadarDTO;
import co.com.datacom.reportes.service.IcoPorDepartamentoServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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
public class IcosPorDepartamentoController {
    @Autowired
    private IcoPorDepartamentoServiceImpl service;

    @GetMapping(value ="/icos-por-departamento-radar/{id}/{estudio}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RadarResponse> icosPorDepartamentoRadar(@PathVariable("id") Long id, @PathVariable("estudio") Long tipoEstudioID) throws Exception {
        log.info("DepartamentoID: " + id + " EstudioID: " + tipoEstudioID);
        RadarResponse response = this.service.icosPorDepartamentosRadar(id, tipoEstudioID);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping(value ="/icos-por-departamento-resumido-csv/{id}/{estudio}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<byte[]> icosPorDepartamentoResumidosCsv(@PathVariable("id") Long id, @PathVariable("estudio") Long tipoEstudioID) throws Exception {
        byte[] adjunto = null;
        log.info("ID de consulta: " + id);
        try {
           adjunto = this.service.icosPorDepartamentoExcelResumido(id, tipoEstudioID);
        } catch (Exception e) {
            log.error("Error Controller IcosPorDepartamentoController: " +  e.getMessage());
            return new ResponseEntity<>(adjunto, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(adjunto, HttpStatus.OK);
    }
    @GetMapping(value ="/icos-por-departamento-extendido-csv/{id}/{estudio}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<byte[]> icosPorDepartamentoextendidoCsv(@PathVariable("id") Long id, @PathVariable("estudio") Long tipoEstudioID) throws Exception {
        byte[] adjunto = null;
        log.info("ID de consulta: " + id);
        try {
            adjunto = this.service.icosPorDepartamentosExtendidoExcel(id, tipoEstudioID);
        } catch (Exception e) {
            log.error("Error Controller IcosPorDepartamentoController: " +  e.getMessage());
            return new ResponseEntity<>(adjunto, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(adjunto, HttpStatus.OK);
    }
}
