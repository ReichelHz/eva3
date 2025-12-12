package com.ciisa.eva3.controller;

import com.ciisa.eva3.entity.ProfesorSupervisor;
import com.ciisa.eva3.service.ProfesorSupervisorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/profesores")
public class ProfesorSupervisorController {

    private final ProfesorSupervisorService profesorSupervisorService;

    public ProfesorSupervisorController(ProfesorSupervisorService profesorSupervisorService) {
        this.profesorSupervisorService = profesorSupervisorService;
    }

    @PostMapping
    public ResponseEntity<ProfesorSupervisor> crearProfesor(@Valid @RequestBody ProfesorSupervisor profesor) {
        ProfesorSupervisor nuevoProfesor = profesorSupervisorService.crear(profesor);
        return new ResponseEntity<>(nuevoProfesor, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProfesorSupervisor>> listarProfesores() {
        List<ProfesorSupervisor> profesores = profesorSupervisorService.listar();
        return ResponseEntity.ok(profesores);
    }

    @GetMapping("/{idProfesor}")
    public ResponseEntity<ProfesorSupervisor> obtenerProfesor(@PathVariable Long idProfesor) {
        ProfesorSupervisor profesor = profesorSupervisorService.buscarPorId(idProfesor);
        return ResponseEntity.ok(profesor);
    }

    @PutMapping("/{idProfesor}")
    public ResponseEntity<ProfesorSupervisor> actualizarProfesor(@PathVariable Long idProfesor,
                                                                  @Valid @RequestBody ProfesorSupervisor profesorActualizado) {
        ProfesorSupervisor profesor = profesorSupervisorService.actualizar(idProfesor, profesorActualizado);
        return ResponseEntity.ok(profesor);
    }

    @DeleteMapping("/{idProfesor}")
    public ResponseEntity<Map<String, String>> eliminarProfesor(@PathVariable Long idProfesor) {
        profesorSupervisorService.eliminar(idProfesor);
        return ResponseEntity.ok(Map.of("mensaje", "Eliminado con éxito"));
    }
}
