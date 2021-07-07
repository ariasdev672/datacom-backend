package co.com.datacom.service;

import co.com.datacom.entity.ProductosVivienda;

public interface IProductosViviendaService extends IGenericoService<ProductosVivienda> {
	
	void eliminarPorId(Long id);

}
