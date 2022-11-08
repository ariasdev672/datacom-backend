package co.com.datacom.reportes.service;

import co.com.datacom.entity.Municipio;
import co.com.datacom.reportes.clases.RadarResponse;
import co.com.datacom.reportes.dto.IcoRadarDTO;
import co.com.datacom.reportes.repository.CountJacMunicipioRepository;
import co.com.datacom.reportes.repository.IIcoRadarRepository;
import co.com.datacom.repository.MunicipioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class IcoPorMunicipioServiceImpl {
    @Autowired
    private IIcoRadarRepository repository;
    @Autowired
    private CountJacMunicipioRepository countJacMunicipioRepository;
    @Autowired
    private MunicipioRepository municipioRepository;

    public RadarResponse icosPorMunicipioRadar(Long id, Long tipoEstudioID) {
        Municipio municipio = this.municipioRepository.findById(id).get();
        List<IcoRadarDTO> icos = this.repository.icosPorMunicipiosRadar(id, tipoEstudioID);
        Integer totalJac = this.countJacMunicipioRepository.countJacMunicipio(id, tipoEstudioID);
        return RadarResponse.builder()
                .titulo(municipio.getNombreMunicipio() + ", " + municipio.getDepartamento().getNombreDepartamento())
                .totalJac(totalJac)
                .fecha(new Date().toString())
                .data(icos)
                .build();
    }
}
