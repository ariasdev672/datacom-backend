package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.CalidadDeVida;
import co.com.datacom.entity.InformacionGeneral;
import co.com.datacom.entity.Municipio;
import co.com.datacom.entity.PoblacionPorRangoDeEdad;
import co.com.datacom.repository.CalidadDeVidaRepository;
import co.com.datacom.repository.MunicipioRepository;
import co.com.datacom.service.IFichaMunicipioService;

@Service
public class FichaMunicipioServiceImpl implements IFichaMunicipioService {
	
	@Autowired
    private MunicipioRepository municipioRepository;
	
	@Autowired
    private CalidadDeVidaRepository calidadDeVidaRepository;

	@Override
	public InformacionGeneral informacionGeneral(Long municipioID) {
		 Optional<Municipio> oMunicipio = municipioRepository.findById(municipioID);
		 if(oMunicipio.isPresent()) {
			 return oMunicipio.get().getInformacionGeneral();
		 }
		return null;
	}

	@Override
	public List<PoblacionPorRangoDeEdad> poblacion(Long municipioID) {
		Optional<Municipio> oMunicipio = municipioRepository.findById(municipioID);
		 if(oMunicipio.isPresent()) {
			 return oMunicipio.get().getPoblacionPorRangoDeEdads();
		 }
		return null;
	}

	@Override
	public List<CalidadDeVida> calidadDeVida(Long municipioID) {
		return calidadDeVidaRepository.findByMunicipioId(municipioID);
	}

}
