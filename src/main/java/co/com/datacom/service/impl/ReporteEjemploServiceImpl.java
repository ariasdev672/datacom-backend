package co.com.datacom.service.impl;

import co.com.datacom.reportes.dto.RVEncuestadorDTO;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.*;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class ReporteEjemploServiceImpl {

    public Connection conexion() throws ClassNotFoundException, SQLException {
        Class.forName("org.mariadb.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mariadb://localhost:13306/datacom"
                ,"root","Sonedin");
        return conn;
    }

    public byte[] reporte(String id) throws FileNotFoundException, JRException, SQLException {
        
        //Ruta Prod: /home/datacom/datacom-backend/reportes
        //Ruta Local: "/home/datacom/datacom-backend/reportes/"

        byte[] reporte = null;

        Connection conn = null;

        //String path = "/home/enarvaezo/code/datacom-project/reportes/";
        String path = "/home/datacom/datacom-backend/reportes";

        //File file = new File("/home/enarvaezo/code/datacom-project/reportes/VEncuestador.jrxml");
        File file = new File("/home/datacom/datacom-backend/reportes/ViviendaConsolidadoPorComunidad.jrxml");

        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        /*
        * Sub reporte Nombre comunidad
        * */
        File subNombreComunidad = new File("/home/datacom/datacom-backend/reportes/VNombreComunidad.jrxml");
        JasperReport jasperReportSubNombreComunidad = JasperCompileManager.compileReport(subNombreComunidad.getAbsolutePath());

        File subNoViviendas = new File("/home/datacom/datacom-backend/reportes/VNoViviendasPorComunidad.jrxml");
        JasperReport jasperReportSubNoViviendas = JasperCompileManager.compileReport(subNoViviendas.getAbsolutePath());

        File subTenencia = new File("/home/datacom/datacom-backend/reportes/tenencia_viviendas.jrxml");
        JasperReport jasperReportSubTenencia = JasperCompileManager.compileReport(subTenencia.getAbsolutePath());

        File subMaterialParedes = new File("/home/datacom/datacom-backend/reportes/material_paredes.jrxml");
        JasperReport jasperReportSubMaterialParedes = JasperCompileManager.compileReport(subMaterialParedes.getAbsolutePath());

        File subMaterialTechos = new File("/home/datacom/datacom-backend/reportes/material_techos.jrxml");
        JasperReport jasperReportSubMaterialTechos = JasperCompileManager.compileReport(subMaterialTechos.getAbsolutePath());

        File subMaterialPisos = new File("/home/datacom/datacom-backend/reportes/material_pisos.jrxml");
        JasperReport jasperReportSubMaterialPisos = JasperCompileManager.compileReport(subMaterialPisos.getAbsolutePath());

        File subServiciosPublicos = new File("/home/datacom/datacom-backend/reportes/servicios_publicos.jrxml");
        JasperReport jasperReportSubServiciosPublicos = JasperCompileManager.compileReport(subServiciosPublicos.getAbsolutePath());

        File subExcretas = new File("/home/datacom/datacom-backend/reportes/manejo_excretas.jrxml");
        JasperReport jasperReportSubExcretas = JasperCompileManager.compileReport(subExcretas.getAbsolutePath());

        File subResiduos = new File("/home/datacom/datacom-backend/reportes/manejo_residuos.jrxml");
        JasperReport jasperReportSubResiduos = JasperCompileManager.compileReport(subResiduos.getAbsolutePath());

        File subRiesgos = new File("/home/datacom/datacom-backend/reportes/riesgos.jrxml");
        JasperReport jasperReportSubRiesgos = JasperCompileManager.compileReport(subRiesgos.getAbsolutePath());

        File subAcueducto = new File("/home/datacom/datacom-backend/reportes/frecuencia_acueducto.jrxml");
        JasperReport jasperReportSubAcueducto = JasperCompileManager.compileReport(subAcueducto.getAbsolutePath());

        File subCalidadAgua = new File("/home/datacom/datacom-backend/reportes/calidad_agua.jrxml");
        JasperReport jasperReportSubCalidadAgua = JasperCompileManager.compileReport(subCalidadAgua.getAbsolutePath());

        File subFuentes = new File("/home/datacom/datacom-backend/reportes/fuentes_agua.jrxml");
        JasperReport jasperReportSubFuentes = JasperCompileManager.compileReport(subFuentes.getAbsolutePath());

        File subAlmacenamiento = new File("/home/datacom/datacom-backend/reportes/almacenamiento_agua.jrxml");
        JasperReport jasperReportSubAlmacenamiento = JasperCompileManager.compileReport(subAlmacenamiento.getAbsolutePath());

        File subHabitaciones = new File("/home/datacom/datacom-backend/reportes/VNoHabitaciones.jrxml");
        JasperReport jasperReportSubHabitaciones = JasperCompileManager.compileReport(subHabitaciones.getAbsolutePath());

        Map<String, Object> parameters = new HashMap<>();

        try {

            conn = conexion();

            parameters.put("comunidadID", id);
            parameters.put("subHabitaciones", jasperReportSubAlmacenamiento);
            parameters.put("subAlmacenamiento", jasperReportSubAlmacenamiento);
            parameters.put("subFuentes", jasperReportSubFuentes);
            parameters.put("subCalidadAgua", jasperReportSubCalidadAgua);
            parameters.put("subAcueducto", jasperReportSubAcueducto);
            parameters.put("subRiesgos", jasperReportSubRiesgos);
            parameters.put("subResiduos", jasperReportSubResiduos);
            parameters.put("subExcretas", jasperReportSubExcretas);
            parameters.put("subNombreComunidad", jasperReportSubNombreComunidad);
            parameters.put("subNoViviendas", jasperReportSubNoViviendas);
            parameters.put("subTenencia", jasperReportSubTenencia);
            parameters.put("subMaterialParedes", jasperReportSubMaterialParedes);
            parameters.put("subMaterialTechos", jasperReportSubMaterialTechos);
            parameters.put("subMaterialPisos", jasperReportSubMaterialPisos);
            parameters.put("subServiciosPublicos", jasperReportSubServiciosPublicos);


            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conn);


            JasperExportManager.exportReportToPdfFile(jasperPrint, path + "Reporte.pdf");

            reporte = JasperExportManager.exportReportToPdf(jasperPrint);

        }catch (Exception e) {
            log.info("Error al ejecutar el reporte");
            log.error(e.getMessage());
        }finally {

        }

        return reporte;
    }


}
