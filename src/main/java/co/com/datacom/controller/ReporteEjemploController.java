package co.com.datacom.controller;

import co.com.datacom.service.impl.ReporteEjemploServiceImpl;
import net.sf.jasperreports.engine.JRException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileNotFoundException;
import java.sql.SQLException;

@RestController
@RequestMapping(value = "/reporte-de-ejemplo")
public class ReporteEjemploController {

    @Autowired
    private ReporteEjemploServiceImpl service;

    @GetMapping(value = "/{id}")
    public byte[] index(@PathVariable("id") String id) throws JRException, SQLException, FileNotFoundException {
        return service.reporte(id);
    }
}
