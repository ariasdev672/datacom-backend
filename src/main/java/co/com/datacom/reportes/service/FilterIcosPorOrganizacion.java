package co.com.datacom.reportes.service;

import co.com.datacom.projections.IcoEvaluacionProjection;
import co.com.datacom.reportes.dto.FilterIcosPorOrganizacionDTO;
import co.com.datacom.repository.IIcoEvaluacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilterIcosPorOrganizacion {
    private IIcoEvaluacionRepository repository;

    public FilterIcosPorOrganizacion(IIcoEvaluacionRepository repository) {
        this.repository = repository;
    }

    public List<IcoEvaluacionProjection> filter(FilterIcosPorOrganizacionDTO filter){
        if(filter.getIcoReciente()){
            return this.repository.filterIcoRecientePorOrganizacion(filter.getOrganizacionId());
        }
        return repository.filterIcosPorOrganizacion(filter.getOrganizacionId());
    }


}
