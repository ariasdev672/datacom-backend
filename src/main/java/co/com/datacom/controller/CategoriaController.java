package co.com.datacom.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.entity.Categoria;
import co.com.datacom.service.ICategoriaService;

@Validated
@RestController
@RequestMapping(value = "/categoria")
public class CategoriaController {
	
	@Autowired
	private ICategoriaService iCategoriaService;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> listar() throws Exception {
		return ResponseEntity.ok().body(this.iCategoriaService.listar());
	}
	
	@GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {		
		Optional<Categoria> oCategoria = this.iCategoriaService.listarPorId(id);
		if(oCategoria.isPresent()) {
			return ResponseEntity.ok().body(oCategoria.get());
		}
		return ResponseEntity.notFound().build();		
	}

	@PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Long> registrar(@RequestBody Categoria categoria) throws Exception {		
		Long categoriaID = this.iCategoriaService.guardar(categoria);
		return ResponseEntity.status(HttpStatus.CREATED).body(categoriaID);
	}
	
	@PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> modificar(@RequestBody Categoria categoria, @PathVariable("id") Long id) throws Exception {
		
		Optional<Categoria> oCategoria = this.iCategoriaService.listarPorId(id);
		
		if(!oCategoria.isPresent()) {
			return ResponseEntity.notFound().build();
		}
		
		Categoria categoriaDB = oCategoria.get();
		categoriaDB.setCodigo(categoria.getCodigo());
		categoriaDB.setDescripcion(categoria.getDescripcion());
		categoriaDB.setEstado(categoria.getEstado());
		categoriaDB.setUsuarioActualizacion(categoria.getUsuarioActualizacion());
		
		return ResponseEntity.status(HttpStatus.CREATED).body(iCategoriaService.guardar(categoriaDB));		
		
	}
	
	

}
