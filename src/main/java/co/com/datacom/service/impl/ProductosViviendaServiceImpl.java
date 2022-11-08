package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.ProductosVivienda;
import co.com.datacom.repository.IProductosViviendaRepository;
import co.com.datacom.service.IProductosViviendaService;

@Service
public class ProductosViviendaServiceImpl implements IProductosViviendaService {
	
	@Autowired
	private IProductosViviendaRepository repository;

	@Override
	public Long guardar(ProductosVivienda t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<ProductosVivienda> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<ProductosVivienda> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

	@Override
	public void eliminarPorId(Long id) {
		repository.deleteById(id);		
	}

}
