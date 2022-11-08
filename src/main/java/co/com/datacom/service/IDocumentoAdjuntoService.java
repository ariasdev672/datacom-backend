package co.com.datacom.service;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import co.com.datacom.entity.DocumentoAdjunto;

public interface IDocumentoAdjuntoService {
	
	public Resource verArchivo(String nombreArchivo) throws MalformedURLException;
	
	public DocumentoAdjunto subirArchivo(MultipartFile archivo) throws IOException;
	
	public boolean eliminar(String nombreArchivo);
	
	public Path getPath(String nombreArchivo);
	
	public byte[] download(String nombreArchivo)throws MalformedURLException;
	
	public List<DocumentoAdjunto> listar();
	
	public DocumentoAdjunto listarPorId(Long id);

}
