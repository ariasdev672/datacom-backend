package co.com.datacom.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import co.com.datacom.entity.DocumentoAdjunto;
import co.com.datacom.service.IDocumentoAdjuntoService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(value = "/documento-adjunto")
public class DocumentoAdjuntoController {
	
	@Autowired
	private IDocumentoAdjuntoService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }
	
	
	
	@PostMapping(value ="/", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<DocumentoAdjunto> registrar(
			@RequestParam("archivo") List<MultipartFile> archivo) throws IOException{
		
		System.out.println("Archivo");
		DocumentoAdjunto documento = null;			
			
		if (!archivo.isEmpty()) {
			try {
				documento = service.subirArchivo(archivo.get(0));
			} catch (IOException e) {
				log.info("Ocurrió un error al subir los archivos");
				log.error(e.getMessage());
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(documento);
			}
		}
		
		return ResponseEntity.status(HttpStatus.CREATED).body(documento);
		
	}
	
	@PostMapping("/upload")
	public ResponseEntity<DocumentoAdjunto> handleFileUpload(@RequestPart(value = "file") final MultipartFile uploadfile) throws IOException {
		System.out.println("Llega al controlador");
		DocumentoAdjunto documento = null;	
		if (!uploadfile.isEmpty()) {
			try {
				documento = service.subirArchivo(uploadfile);
			} catch (IOException e) {
				log.info("Ocurrió un error al subir el archivo");
				log.error(e.getMessage());
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(documento);
			}
		}
		
		return ResponseEntity.status(HttpStatus.CREATED).body(documento);
	}
	
	@GetMapping(value = "/{id}", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
	public ResponseEntity<byte[]> descargarArchivoPorNombre(@PathVariable("id") Long id) throws IOException {
		//Descargar
		byte[] adjunto = null;		
		DocumentoAdjunto documento = null;	
		try {
			documento = service.listarPorId(id);
			adjunto = service.download(documento.getNombre());
		} catch (Exception e) {
			return new ResponseEntity<>(adjunto, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<>(adjunto, HttpStatus.OK);
	}

}
