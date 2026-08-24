package co.com.datacom.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.com.datacom.dto.ColaboradorRutaRequestDto;
import co.com.datacom.dto.ColaboradorRutaResponseDto;
import co.com.datacom.entity.ColaboradorRuta;
import co.com.datacom.service.IColaboradorRutaService;

@RestController
@RequestMapping(value = "/api/v1/colaborador-rutas")
public class ColaboradorRutaController {

    @Autowired
    private IColaboradorRutaService iColaboradorRutaService;

    @GetMapping(value = "/{colaboradorId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ColaboradorRutaResponseDto> listarPorColaborador(
            @PathVariable("colaboradorId") String colaboradorId) throws Exception {
        List<ColaboradorRuta> rutas = iColaboradorRutaService.listarPorColaborador(colaboradorId);

        ColaboradorRutaResponseDto response = new ColaboradorRutaResponseDto();
        response.setColaboradorId(colaboradorId);

        List<ColaboradorRutaResponseDto.RutaItem> items = new ArrayList<>();
        for (ColaboradorRuta r : rutas) {
            ColaboradorRutaResponseDto.RutaItem item = new ColaboradorRutaResponseDto.RutaItem();
            item.setId(r.getId());
            item.setRutaPath(r.getRutaPath());
            item.setRutaNombre(r.getRutaNombre());
            items.add(item);
        }
        response.setRutas(items);

        return ResponseEntity.ok().body(response);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE,
                 produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> guardar(@RequestBody ColaboradorRutaRequestDto request) throws Exception {
        iColaboradorRutaService.guardar(
            request.getColaboradorId(),
            request.getRutaPaths(),
            request.getRutaNombres()
        );
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
