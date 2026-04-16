package com.empresa.backend.controllers;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST para comprobar el estado basico de la API.
 */
@RestController
public class HealthController {

    /**
     * Comprueba el estado del backend.
     *
     * @return estado basico de la aplicacion
     */
    @GetMapping("/api/health")
    public ResponseEntity<Map<String, String>> getHealth() {
        return ResponseEntity.ok(Map.of("status", "UP"));
    }
}
