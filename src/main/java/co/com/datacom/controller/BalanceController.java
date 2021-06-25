package co.com.datacom.controller;

import co.com.datacom.entity.Balance;
import co.com.datacom.entity.NivelAdministrativo;
import co.com.datacom.service.BalanceService;
import co.com.datacom.service.NivelAdministrativoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping(value = "/balance")
public class BalanceController {
    @Autowired
    private BalanceService balanceService;


    @GetMapping(value ="/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listar() throws Exception {
        return ResponseEntity.ok().body(this.balanceService.listar());
    }

    @GetMapping(value ="/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> listarPorId(@PathVariable("id") Long id) throws Exception {
        Optional<Balance> oBalance= this.balanceService.listarPorId(id);
        if(oBalance.isPresent()) {
            return ResponseEntity.ok().body(oBalance.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Long> registrar(@RequestBody Balance balance) throws Exception {
        Long balanceID = this.balanceService.guardar(balance);
        return ResponseEntity.status(HttpStatus.CREATED).body(balanceID);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> modificar(@RequestBody Balance balance, @PathVariable("id") Long id) throws Exception {

        Optional<Balance> oBalance = this.balanceService.listarPorId(id);

        if(!oBalance.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Balance balanceBD = oBalance.get();
        balance.setFechaCreacion(balanceBD.getFechaCreacion());
        balance.setUsuarioCreacion(balanceBD.getUsuarioCreacion());
        balance.setFechaActualizacion(balanceBD.getFechaActualizacion());
        balance.setUsuarioActualizacion(balanceBD.getUsuarioActualizacion());

        return ResponseEntity.status(HttpStatus.CREATED).body(balanceService.guardar(balance));

    }
}
