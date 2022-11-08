package co.com.datacom.reportes.service;

import co.com.datacom.entity.*;
import co.com.datacom.reportes.clases.RadarResponse;
import co.com.datacom.reportes.dto.IcoExtendidoDTO;
import co.com.datacom.reportes.dto.IcoRadarDTO;
import co.com.datacom.reportes.repository.CountJacDepartamentoRepository;
import co.com.datacom.reportes.repository.IIcoRadarRepository;
import co.com.datacom.repository.DepartamentoRepository;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.CellType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class IcoPorDepartamentoServiceImpl {
    @Autowired private IIcoRadarRepository repository;
    @Autowired private DepartamentoRepository departamentoRepository;
    @Autowired private CountJacDepartamentoRepository countJacDepartamentoRepository;
    @Value("${datacom.path-files}")
    private String pathFile;
    private final static String DIRECTORIO_UPLOAD = "/reportes";
    private HSSFWorkbook libro;


   public RadarResponse icosPorDepartamentosRadar(Long departamentoID, Long tipoEstudioID){
       Departamento departamento = this.departamentoRepository.findById(departamentoID).get();
       List<IcoRadarDTO> icos = this.repository.icosPorDepartamentosRadar(departamentoID, tipoEstudioID);
       Integer totalJac = this.countJacDepartamentoRepository.countJacDepartamento(departamentoID, tipoEstudioID);
       return RadarResponse.builder()
               .titulo(departamento.getNombreDepartamento())
               .totalJac(totalJac)
               .fecha(new Date().toString())
               .data(icos)
               .build();
    }

    public byte[] icosPorDepartamentoExcelResumido(Long departamentoID, Long tipoEstudioID){
        log.info("Service IcoPorDepartamentoServiceImpl, Ingresa al método icosPorDepartamentoExcelResumido: " + departamentoID);
        List<IcoRadarDTO> componentes = repository.icosPorDepartamentosRadar(departamentoID, tipoEstudioID);
        Departamento departamento = departamentoRepository.findById(departamentoID).get();
        String nombreArchivo = "Icos.xls";
        Path rutaArchivo = getPath(nombreArchivo);
        // Se crea el libro
        libro = new HSSFWorkbook();
        // Se crea la hoja de información general
        HSSFSheet hoja = libro.createSheet("Icos");
        // Se crea una fila dentro de la hoja
        HSSFRow encabezado = hoja.createRow(0);
        HSSFRow datos = hoja.createRow(1);
        encabezado.createCell(0).setCellValue("ICOS ORGANIZACIONES " + departamento.getNombreDepartamento());
        datos.createCell(0).setCellValue("COMPONENTE");
        datos.createCell(1).setCellValue("CALIFICACION");

        for (int i = 1; i <= componentes.size(); ++i) {
            IcoRadarDTO ico = componentes.get(i-1);
            HSSFRow datosIco = hoja.createRow(i + 1);
            datosIco.createCell(0).setCellValue(ico.getTema());
            datosIco.createCell(1).setCellValue(ico.getCalificacion());
        }
        try {
            File file;
            file = rutaArchivo.toFile();
            FileOutputStream elFichero = new FileOutputStream(rutaArchivo.toFile());
            libro.write(elFichero);
            elFichero.close();
            return Files.readAllBytes(file.toPath());
        } catch (Exception e) {
            log.error("Error en el servicio: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public byte[] icosPorDepartamentosExtendidoExcel(Long departamentoID, Long tipoEstudioID){
        log.info("Service IcoPorDepartamentoServiceImpl, Ingresa al método icosPorDepartamentosExtendidoExcel: " + departamentoID);
        List<IcoExtendidoDTO> icos = repository.icosPorDepartamentosExtendidoExcel(departamentoID, tipoEstudioID);
        Departamento departamento = departamentoRepository.findById(departamentoID).get();
        String nombreArchivo = "plano_icos.xls";
        Path rutaArchivo = getPath(nombreArchivo);
        // Se crea el libro
        libro = new HSSFWorkbook();
        // Se crea la hoja de información general
        HSSFSheet hoja = libro.createSheet("Icos");
        // Se crea una fila dentro de la hoja
        HSSFRow encabezado = hoja.createRow(0);
        HSSFRow datos = hoja.createRow(1);
        encabezado.createCell(0).setCellValue("ICOS ORGANIZACIONES " + departamento.getNombreDepartamento());
        datos.createCell(0).setCellValue("DEPARTAMENTO");
        datos.createCell(1).setCellValue("MUNICIPIO");
        datos.createCell(2).setCellValue("COMUNIDAD");
        datos.createCell(3).setCellValue("JAC");
        datos.createCell(4).setCellValue("EVALUACION");
        datos.createCell(5).setCellValue("AREA");
        datos.createCell(6).setCellValue("SUBAREA");
        datos.createCell(7).setCellValue("TEMA");
        datos.createCell(8).setCellValue("INDICADOR");
        datos.createCell(9).setCellValue("CALIFICACION");
        datos.createCell(10).setCellValue("DESCRIPTOR");

        for (int i = 1; i <= icos.size(); ++i) {
            IcoExtendidoDTO ico = icos.get(i-1);
            HSSFRow datosIco = hoja.createRow(i + 1);
            datosIco.createCell(0).setCellValue(ico.getDepartamento());
            datosIco.createCell(1).setCellValue(ico.getMunicipio());
            datosIco.createCell(2).setCellValue(ico.getComunidad());
            datosIco.createCell(3).setCellValue(ico.getJac());
            datosIco.createCell(4).setCellValue(ico.getEvaluacion());
            datosIco.createCell(5).setCellValue(ico.getArea());
            datosIco.createCell(6).setCellValue(ico.getSubarea());
            datosIco.createCell(7).setCellValue(ico.getTema());
            datosIco.createCell(8).setCellValue(ico.getIndicador());
            datosIco.createCell(9).setCellValue(ico.getCalificacion());
            datosIco.createCell(10).setCellValue(ico.getDescripcion());
        }
        try {
            File file;
            file = rutaArchivo.toFile();
            FileOutputStream elFichero = new FileOutputStream(rutaArchivo.toFile());
            libro.write(elFichero);
            elFichero.close();
            return Files.readAllBytes(file.toPath());
        } catch (Exception e) {
            log.error("Error en el servicio: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public Path getPath(String nombreArchivo) {
        return Paths.get(this.pathFile + DIRECTORIO_UPLOAD).resolve(nombreArchivo).toAbsolutePath();
    }
}
