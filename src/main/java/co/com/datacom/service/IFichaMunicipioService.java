package co.com.datacom.service;

import java.util.List;

import co.com.datacom.entity.CalidadDeVida;
import co.com.datacom.entity.InformacionGeneral;
import co.com.datacom.entity.PoblacionPorRangoDeEdad;

public interface IFichaMunicipioService {
	
	InformacionGeneral informacionGeneral(Long municipioID);
	
	List<PoblacionPorRangoDeEdad> poblacion(Long municipioID);
	
	List<CalidadDeVida> calidadDeVida(Long municipioID);

}
