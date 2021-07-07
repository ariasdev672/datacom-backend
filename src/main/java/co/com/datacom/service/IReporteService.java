package co.com.datacom.service;

public interface IReporteService {
	
	byte[] fichaMunicipal(Long encuestaID);
	
	byte[] fichaIco(Long encuestaID);
	
	byte[] planTrabajoIco(Long icoID);

}
