package co.com.datacom.service;

import java.util.List;
import java.util.Optional;

public interface IGenericoService<T> {
	Long guardar(T t) throws Exception;
	List<T> listar() throws Exception;
	Optional<T> listarPorId(Long id) throws Exception;
}
