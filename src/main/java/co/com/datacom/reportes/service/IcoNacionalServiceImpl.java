package co.com.datacom.reportes.service;

import co.com.datacom.reportes.clases.RadarResponse;
import co.com.datacom.reportes.dto.IcoRadarDTO;
import co.com.datacom.reportes.repository.CountJacNacionalRepository;
import co.com.datacom.reportes.repository.IIcoRadarRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class IcoNacionalServiceImpl {
    @Autowired private IIcoRadarRepository repository;
    @Autowired private CountJacNacionalRepository countJacNacionalRepository;

    public RadarResponse icoNacionalRadar(Long tipoEstudioID){
        List<IcoRadarDTO> icos = repository.icoNacionalRadar(tipoEstudioID);
        Integer totalJac = this.countJacNacionalRepository.countJacNacional(tipoEstudioID);
        return RadarResponse.builder()
                .titulo("Nacionales")
                .totalJac(totalJac)
                .fecha(new Date().toString())
                .data(icos)
                .build();
    }
}
