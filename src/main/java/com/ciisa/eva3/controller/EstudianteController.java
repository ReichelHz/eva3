package com.ciisa.eva3.controller;

import com.ciisa.eva3.entity.Estudiante;
import com.ciisa.eva3.service.EstudianteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @PostMapping
    public ResponseEntity<Estudiante> crearEstudiante(@Valid @RequestBody Estudiante estudiante) {
        Estudiante nuevoEstudiante = estudianteService.crear(estudiante);
        return new ResponseEntity<>(nuevoEstudiante, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Estudiante>> listarEstudiantes() {
        List<Estudiante> estudiantes = estudianteService.listar();
        return ResponseEntity.ok(estudiantes);
    }

    @GetMapping("/{idEstudiante}")
    public ResponseEntity<Estudiante> obtenerEstudiante(@PathVariable Long idEstudiante) {
        Estudiante estudiante = estudianteService.buscarPorId(idEstudiante);
        return ResponseEntity.ok(estudiante);
    }

    @PutMapping("/{idEstudiante}")
    public ResponseEntity<Estudiante> actualizarEstudiante(@PathVariable Long idEstudiante,
                                                            @Valid @RequestBody Estudiante estudianteActualizado) {
        Estudiante estudiante = estudianteService.actualizar(idEstudiante, estudianteActualizado);
        return ResponseEntity.ok(estudiante);
    }

    @DeleteMapping("/{idEstudiante}")
    public ResponseEntity<Map<String, String>> eliminarEstudiante(@PathVariable Long idEstudiante) {
        estudianteService.eliminar(idEstudiante);
        return ResponseEntity.ok(Map.of("mensaje", "Eliminado con éxito"));
    }
}
