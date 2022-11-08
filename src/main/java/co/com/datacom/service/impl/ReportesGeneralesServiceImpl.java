package co.com.datacom.service.impl;

import co.com.datacom.entity.ReportesGenerales;
import co.com.datacom.repository.IReportesGeneralesRepository;
import co.com.datacom.service.IReportesGeneralesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReportesGeneralesServiceImpl implements IReportesGeneralesService {

    @Autowired
    private IReportesGeneralesRepository repository;

    @Override
    public Long guardar(ReportesGenerales reportesGenerales) throws Exception {
        return repository.save(reportesGenerales).getId();
    }

    @Override
    public List<ReportesGenerales> listar() throws Exception {
        return repository.findAll();
    }

    @Override
    public Optional<ReportesGenerales> listarPorId(Long id) throws Exception {
        return repository.findById(id);
    }
}
