package co.com.datacom.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.entity.ProductosVivienda;
import co.com.datacom.service.IProductosViviendaService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping(value = "productos-vivienda")
public class ProductosViviendaController {
	
	@Autowired
	private IProductosViviendaService service;
	
	@GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.service.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<ProductosVivienda> oProductosVivienda = this.service.listarPorId(id);
        if(oProductosVivienda.isPresent()) {
            return ResponseEntity.ok().body(oProductosVivienda.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody ProductosVivienda productosVivienda) throws Exception {
        log.info("Guardar producto: encuestaID" + productosVivienda.getEncuesta().getId() + " - " + productosVivienda.getProducto().getNombre());
    	Long productosViviendaID = this.service.guardar(productosVivienda);
        return ResponseEntity.status(HttpStatus.CREATED).body(productosViviendaID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody ProductosVivienda productosVivienda, @PathVariable("id") Long id) throws Exception {
    	log.info("Actualizar producto: encuestaID" + productosVivienda.getEncuesta().getId() + " - " + productosVivienda.getProducto().getNombre());
        Optional<ProductosVivienda> oProductosVivienda = this.service.listarPorId(id);
        if(!oProductosVivienda.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        ProductosVivienda productosViviendaDB = oProductosVivienda.get();
        productosVivienda.setFechaCreacion(productosViviendaDB.getFechaCreacion());
        productosVivienda.setUsuarioCreacion(productosViviendaDB.getUsuarioCreacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(productosVivienda));

    }
    
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> eliminar(@PathVariable("id") Long id) throws Exception {

        Optional<ProductosVivienda> productosVivienda = service.listarPorId(id);

        if(!productosVivienda.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        service.eliminarPorId(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(true);
    }

}
