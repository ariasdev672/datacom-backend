package co.com.datacom.reportes.service;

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
public class PlanTrabajoOrganizacion {

    public byte[] descargarPlanTrabajoOrganizacionPdf(String planTrabajoId) throws FileNotFoundException, JRException, SQLException {
        log.info("Entra al servicio: ");
        byte[] reporte = null;
        Connection conn = null;
        //String path = "/home/enarvaezo/code/datacom-project/reportes/";
        String path = "/home/datacom/datacom-backend/reportes/";
        String windowsPath = "C:\\Users\\enarv\\JaspersoftWorkspace\\MyReports";

        //File file = new File("/home/enarvaezo/code/datacom-project/reportes/VEncuestador.jrxml");
        File file = new File(path + "PlanTrabajoOrganizacion.jrxml");

        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> parameters = new HashMap<>();
        parameters.put("organizacionID", planTrabajoId);

        try {
            conn = conexion();
            //JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, new net.sf.jasperreports.engine.JREmptyDataSource());
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conn);
            JasperExportManager.exportReportToPdfFile(jasperPrint, path + "PlanTrabajo.pdf");
            reporte = JasperExportManager.exportReportToPdf(jasperPrint);

        }catch (Exception e) {
            log.info("Error: "+ e.getMessage());
        }finally {
            conn.close();
        }
        return reporte;
    }

    public Connection conexion() throws ClassNotFoundException, SQLException {
        Class.forName("org.mariadb.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mariadb://localhost:13306/datacom"
                ,"root","Sonedin");
        return conn;
    }

}
