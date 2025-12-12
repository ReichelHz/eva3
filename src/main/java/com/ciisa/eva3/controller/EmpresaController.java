package com.ciisa.eva3.controller;

import com.ciisa.eva3.entity.Empresa;
import com.ciisa.eva3.service.EmpresaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/empresas")
public class EmpresaController {

    private final EmpresaService empresaService;

    public EmpresaController(EmpresaService empresaService) {
        this.empresaService = empresaService;
    }

    @PostMapping
    public ResponseEntity<Empresa> crearEmpresa(@Valid @RequestBody Empresa empresa) {
        Empresa nuevaEmpresa = empresaService.crear(empresa);
        return new ResponseEntity<>(nuevaEmpresa, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Empresa>> listarEmpresas() {
        List<Empresa> empresas = empresaService.listar();
        return ResponseEntity.ok(empresas);
    }

    @GetMapping("/{idEmpresa}")
    public ResponseEntity<Empresa> obtenerEmpresa(@PathVariable Long idEmpresa) {
        Empresa empresa = empresaService.buscarPorId(idEmpresa);
        return ResponseEntity.ok(empresa);
    }

    @PutMapping("/{idEmpresa}")
    public ResponseEntity<Empresa> actualizarEmpresa(@PathVariable Long idEmpresa,
                                                      @Valid @RequestBody Empresa empresaActualizada) {
        Empresa empresa = empresaService.actualizar(idEmpresa, empresaActualizada);
        return ResponseEntity.ok(empresa);
    }

    @DeleteMapping("/{idEmpresa}")
    public ResponseEntity<Map<String, String>> eliminarEmpresa(@PathVariable Long idEmpresa) {
        empresaService.eliminar(idEmpresa);
        return ResponseEntity.ok(Map.of("mensaje", "Eliminado con éxito"));
    }
}
