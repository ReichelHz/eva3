package com.ciisa.eva3.controller;

import com.ciisa.eva3.entity.JefeDirecto;
import com.ciisa.eva3.service.JefeDirectoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/jefes-directos")
public class JefeDirectoController {

    private final JefeDirectoService jefeDirectoService;

    public JefeDirectoController(JefeDirectoService jefeDirectoService) {
        this.jefeDirectoService = jefeDirectoService;
    }

    @PostMapping
    public ResponseEntity<JefeDirecto> crearJefeDirecto(@Valid @RequestBody JefeDirecto jefeDirecto) {
        JefeDirecto nuevoJefe = jefeDirectoService.crear(jefeDirecto);
        return new ResponseEntity<>(nuevoJefe, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<JefeDirecto>> listarJefesDirectos() {
        List<JefeDirecto> jefes = jefeDirectoService.listar();
        return ResponseEntity.ok(jefes);
    }

    @GetMapping("/{idJefeDirecto}")
    public ResponseEntity<JefeDirecto> obtenerJefeDirecto(@PathVariable Long idJefeDirecto) {
        JefeDirecto jefeDirecto = jefeDirectoService.buscarPorId(idJefeDirecto);
        return ResponseEntity.ok(jefeDirecto);
    }

    @PutMapping("/{idJefeDirecto}")
    public ResponseEntity<JefeDirecto> actualizarJefeDirecto(@PathVariable Long idJefeDirecto,
                                                              @Valid @RequestBody JefeDirecto jefeDirectoActualizado) {
        JefeDirecto jefeDirecto = jefeDirectoService.actualizar(idJefeDirecto, jefeDirectoActualizado);
        return ResponseEntity.ok(jefeDirecto);
    }

    @DeleteMapping("/{idJefeDirecto}")
    public ResponseEntity<Map<String, String>> eliminarJefeDirecto(@PathVariable Long idJefeDirecto) {
        jefeDirectoService.eliminar(idJefeDirecto);
        return ResponseEntity.ok(Map.of("mensaje", "Eliminado con éxito"));
    }
}
