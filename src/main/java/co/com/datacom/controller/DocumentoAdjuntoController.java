package co.com.datacom.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import co.com.datacom.service.IDocumentoAdjuntoService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(value = "/documento-adjunto")
public class DocumentoAdjuntoController {
	
	@Autowired
	private IDocumentoAdjuntoService service;
	
	
	
	@PostMapping("/")
	public ResponseEntity<Long> registrar(
			@RequestParam("archivo") MultipartFile archivo) throws IOException{
		int radicadoID = 0;
	
		
			
			
				if (!archivo.isEmpty()) {
					try {
						service.subirArchivo(archivo);
					} catch (IOException e) {
						log.info("Ocurrió un error al subir los archivos");
						log.error(e.getMessage());
					}
				}
			
		
		//response.put("radicado", radicadoID);
		
			return ResponseEntity.status(HttpStatus.CREATED).body(10L);
		
	}

}
