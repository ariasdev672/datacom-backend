package co.com.datacom.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.com.datacom.entity.Producto;
import co.com.datacom.repository.IProductosRepository;
import co.com.datacom.service.IProductoService;
@Service
public class ProductoServiceImpl implements IProductoService {
	
	@Autowired
	private IProductosRepository repository;

	@Override
	public Long guardar(Producto t) throws Exception {
		return repository.save(t).getId();
	}

	@Override
	public List<Producto> listar() throws Exception {
		return repository.findAll();
	}

	@Override
	public Optional<Producto> listarPorId(Long id) throws Exception {
		return repository.findById(id);
	}

}
