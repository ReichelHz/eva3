package com.ciisa.eva3.controller;

import com.ciisa.eva3.entity.Practica;
import com.ciisa.eva3.service.PracticaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/profesores/practicas")
public class ProfesorPracticaController {

    private final PracticaService practicaService;

    public ProfesorPracticaController(PracticaService practicaService) {
        this.practicaService = practicaService;
    }

    @PostMapping
    public ResponseEntity<Practica> crearPractica(@Valid @RequestBody Practica practica) {
        Practica nuevaPractica = practicaService.crear(practica);
        return new ResponseEntity<>(nuevaPractica, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Practica>> listarTodasLasPracticas() {
        List<Practica> practicas = practicaService.listar();
        return ResponseEntity.ok(practicas);
    }

    @GetMapping("/{idPractica}")
    public ResponseEntity<Practica> obtenerPractica(@PathVariable Long idPractica) {
        Practica practica = practicaService.buscarPorId(idPractica);
        return ResponseEntity.ok(practica);
    }

    @PutMapping("/{idPractica}")
    public ResponseEntity<Practica> actualizarPractica(@PathVariable Long idPractica,
                                                        @Valid @RequestBody Practica practicaActualizada) {
        Practica practica = practicaService.actualizar(idPractica, practicaActualizada);
        return ResponseEntity.ok(practica);
    }

    @DeleteMapping("/{idPractica}")
    public ResponseEntity<Map<String, String>> eliminarPractica(@PathVariable Long idPractica) {
        practicaService.eliminar(idPractica);
        return ResponseEntity.ok(Map.of("mensaje", "Eliminado con éxito"));
    }
}
