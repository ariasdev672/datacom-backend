package co.com.datacom.service.impl;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import co.com.datacom.entity.DocumentoAdjunto;
import co.com.datacom.repository.IDocumentoAdjuntoRepository;
import co.com.datacom.service.IDocumentoAdjuntoService;

@Service
public class DocumentoAdjuntoServiceImpl implements IDocumentoAdjuntoService {
	
	@Autowired
	private IDocumentoAdjuntoRepository repository;
	
	@Value("${datacom.path-files}")
	private String pathFile;
	
	private final static String DIRECTORIO_UPLOAD = "/attachments";

	@Override
	public Resource verArchivo(String nombreArchivo) throws MalformedURLException {
		Path rutaArchivo = getPath(nombreArchivo);			
		Resource recurso = new UrlResource(rutaArchivo.toUri());
		
		return recurso;	
	}

	@Override
	public DocumentoAdjunto subirArchivo(MultipartFile archivo) throws IOException {
		String nombreArchivo = UUID.randomUUID().toString() + "_" +  archivo.getOriginalFilename().replace(" ", "");
		
		Path rutaArchivo = getPath(nombreArchivo);		
		
		
		
		Files.copy(archivo.getInputStream(), rutaArchivo);
		
		DocumentoAdjunto da = new DocumentoAdjunto();
		da.setNombre(nombreArchivo);
		da.setNombreOriginal(archivo.getOriginalFilename());
		da.setContentType(archivo.getContentType());
		da.setTamanio(archivo.getSize());
		
		return repository.save(da);
	}

	@Override
	public boolean eliminar(String nombreArchivo) {
		if(nombreArchivo != null && nombreArchivo.length() > 0) {
			Path rutaArchivo = getPath(nombreArchivo);
			File archivo = rutaArchivo.toFile();
			if(archivo.exists() && archivo.canRead()) {
				archivo.delete();
				return true;
			}
		}		
		return false;
	}

	@Override
	public Path getPath(String nombreArchivo) {
		return Paths.get(this.pathFile + DIRECTORIO_UPLOAD).resolve(nombreArchivo).toAbsolutePath();
	}

	@Override
	public byte[] download(String nombreArchivo) throws MalformedURLException {
		Path rutaArchivo = getPath(nombreArchivo);			
		File archivo = rutaArchivo.toFile();
		
		try {
			return Files.readAllBytes(archivo.toPath());
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<DocumentoAdjunto> listar() {
		return repository.findAll();
	}

	@Override
	public DocumentoAdjunto listarPorId(Long id) {
		return repository.findById(id).get();
	}

	

}
