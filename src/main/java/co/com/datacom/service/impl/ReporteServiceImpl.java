package co.com.datacom.service.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.Encuesta;
import co.com.datacom.repository.IEncuestaRepository;
import co.com.datacom.service.IReporteService;

@Service
public class ReporteServiceImpl implements IReporteService {
	
	@Autowired
	private IEncuestaRepository repository;
	
	private HSSFWorkbook libro;
	private XWPFDocument document;

	@Override
	public byte[] fichaMunicipal(Long encuestaID) {
		
		Encuesta encuesta = repository.findById(encuestaID).get();
		
		// Se crea el libro
        libro = new HSSFWorkbook();

        // Se crea una hoja dentro del libro
        HSSFSheet hoja = libro.createSheet();

        // Se crea una fila dentro de la hoja
        HSSFRow fila = hoja.createRow(0);

        // Se crea una celda dentro de la fila
        HSSFCell celda = fila.createCell((short) 0);

        // Se crea el contenido de la celda y se mete en ella.
        HSSFRichTextString texto = new HSSFRichTextString("hola mundo");
        celda.setCellValue(texto);
        
     // Se salva el libro.
        try {
        	File file;
			file = new File("/home/enarvaezo/code/datacom-project/upload/holamundo.xls");
            FileOutputStream elFichero = new FileOutputStream("/home/enarvaezo/code/datacom-project/upload/holamundo.xls");
            libro.write(elFichero);
            elFichero.close();
            return Files.readAllBytes(file.toPath());
        } catch (Exception e) {
            e.printStackTrace();
        }
		
//		try {
//			FileInputStream archivo = new FileInputStream("/home/enarvaezo/code/datacom-project/upload/archivo.xls");
//			
//			workbook = new XSSFWorkbook(archivo);
//			workbook.removeSheetAt(0);
//			workbook.createSheet();
//			XSSFSheet sheet = workbook.getSheetAt(0);
//			workbook.setSheetName(0, "Ficha Municipal");
//			
//			XSSFRow encabezado  = sheet.createRow(0);
//			
//			encabezado.createCell(0).setCellValue("Identificacion");
//			
//			File file;
//			file = new File("/home/enarvaezo/code/datacom-project/upload/archivo.xls");
//			
//			try (FileOutputStream fileOuS = new FileOutputStream(file)) {
//				if (file.exists()) {
//				}
//				workbook.write(fileOuS);
//				workbook.setForceFormulaRecalculation(true);
//				fileOuS.flush();
//				fileOuS.close();
//				workbook.getForceFormulaRecalculation();
//				return Files.readAllBytes(file.toPath());
//			} catch (FileNotFoundException e) {
//				e.printStackTrace();
//			} catch (IOException e) {
//				e.printStackTrace();
//			}
//			
//		} catch (Exception e) {
//			// TODO: handle exception
//		}
		
		return null;
	}

}
