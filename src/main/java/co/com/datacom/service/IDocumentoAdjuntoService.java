package co.com.datacom.service;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface IDocumentoAdjuntoService {
	
public Resource verArchivo(String nombreArchivo) throws MalformedURLException;
	
	public Long subirArchivo(MultipartFile archivo) throws IOException;
	
	public boolean eliminar(String nombreArchivo);
	
	public Path getPath(String nombreArchivo);
	
	public byte[] download(String nombreArchivo)throws MalformedURLException;

}
