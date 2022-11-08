package co.com.datacom.reportes.controller;

import co.com.datacom.reportes.clases.RadarResponse;
import co.com.datacom.reportes.dto.IcoRadarDTO;
import co.com.datacom.reportes.service.IcoNacionalServiceImpl;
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
public class IcosNacionalController {
    @Autowired
    private IcoNacionalServiceImpl service;

    @GetMapping(value ="/ico-nacional-radar/{estudio}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RadarResponse> icoNacionalRadar(@PathVariable("estudio") Long tipoEstudioID) throws Exception {
       RadarResponse radarResponse = this.service.icoNacionalRadar(tipoEstudioID);
        return ResponseEntity.ok().body(radarResponse);
    }
}
