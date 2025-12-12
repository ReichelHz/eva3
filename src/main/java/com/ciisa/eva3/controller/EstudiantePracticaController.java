package com.ciisa.eva3.controller;

import com.ciisa.eva3.entity.Estudiante;
import com.ciisa.eva3.entity.Practica;
import com.ciisa.eva3.exception.ResourceNotFoundException;
import com.ciisa.eva3.service.EstudianteService;
import com.ciisa.eva3.service.PracticaService;
import com.ciisa.eva3.repository.PracticaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/estudiantes/{idEstudiante}/practicas")
public class EstudiantePracticaController {

    private final PracticaService practicaService;
    private final EstudianteService estudianteService;
    private final PracticaRepository practicaRepository;

    public EstudiantePracticaController(PracticaService practicaService,
                                         EstudianteService estudianteService,
                                         PracticaRepository practicaRepository) {
        this.practicaService = practicaService;
        this.estudianteService = estudianteService;
        this.practicaRepository = practicaRepository;
    }

    @PostMapping
    public ResponseEntity<Practica> crearPractica(@PathVariable Long idEstudiante,
                                                   @Valid @RequestBody Practica practica) {
        Estudiante estudiante = estudianteService.buscarPorId(idEstudiante);
        practica.setEstudiante(estudiante);
        Practica nuevaPractica = practicaService.crear(practica);
        return new ResponseEntity<>(nuevaPractica, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Practica>> listarPracticasPorEstudiante(@PathVariable Long idEstudiante) {
        // Validar que el estudiante existe
        estudianteService.buscarPorId(idEstudiante);
        List<Practica> practicas = practicaRepository.findByEstudianteId(idEstudiante);
        return ResponseEntity.ok(practicas);
    }

    @GetMapping("/{idPractica}")
    public ResponseEntity<Practica> obtenerPractica(@PathVariable Long idEstudiante,
                                                     @PathVariable Long idPractica) {
        // Validar que el estudiante existe
        estudianteService.buscarPorId(idEstudiante);
        Practica practica = practicaService.buscarPorId(idPractica);
        validarPracticaPerteneceAEstudiante(practica, idEstudiante);
        return ResponseEntity.ok(practica);
    }

    @PutMapping("/{idPractica}")
    public ResponseEntity<Practica> actualizarPractica(@PathVariable Long idEstudiante,
                                                        @PathVariable Long idPractica,
                                                        @Valid @RequestBody Practica practicaActualizada) {
        // Validar que el estudiante existe
        Estudiante estudiante = estudianteService.buscarPorId(idEstudiante);
        
        // Validar que la práctica existe y pertenece al estudiante
        Practica practicaExistente = practicaService.buscarPorId(idPractica);
        validarPracticaPerteneceAEstudiante(practicaExistente, idEstudiante);
        
        // Asegurar que la práctica mantiene el estudiante original
        practicaActualizada.setEstudiante(estudiante);
        Practica practica = practicaService.actualizar(idPractica, practicaActualizada);
        return ResponseEntity.ok(practica);
    }

    @DeleteMapping("/{idPractica}")
    public ResponseEntity<Map<String, String>> eliminarPractica(@PathVariable Long idEstudiante,
                                                                 @PathVariable Long idPractica) {
        // Validar que el estudiante existe
        estudianteService.buscarPorId(idEstudiante);
        
        // Validar que la práctica existe y pertenece al estudiante
        Practica practica = practicaService.buscarPorId(idPractica);
        validarPracticaPerteneceAEstudiante(practica, idEstudiante);
        
        practicaService.eliminar(idPractica);
        return ResponseEntity.ok(Map.of("mensaje", "Eliminado con éxito"));
    }

    private void validarPracticaPerteneceAEstudiante(Practica practica, Long idEstudiante) {
        if (!practica.getEstudiante().getId().equals(idEstudiante)) {
            throw new ResourceNotFoundException(
                    String.format("La práctica con ID %d no pertenece al estudiante con ID %d", 
                            practica.getId(), idEstudiante));
        }
    }
}
