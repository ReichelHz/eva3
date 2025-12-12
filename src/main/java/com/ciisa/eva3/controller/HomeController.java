package com.ciisa.eva3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Bienvenido a EVA3 - Sistema de Gestión de Prácticas Profesionales");
        response.put("version", "1.0.0");
        response.put("endpoints", new HashMap<String, String>() {{
            put("Prácticas (Profesor)", "GET/POST /profesores/practicas");
            put("Prácticas (Estudiante)", "GET/POST /estudiantes/{id}/practicas");
            put("Estudiantes", "GET/POST /estudiantes");
            put("Empresas", "GET/POST /empresas");
            put("Profesores", "GET/POST /profesores");
            put("Jefes Directos", "GET/POST /jefes-directos");
            put("Consola H2", "GET /h2-console");
        }});
        
        return ResponseEntity.ok(response);
    }
}
