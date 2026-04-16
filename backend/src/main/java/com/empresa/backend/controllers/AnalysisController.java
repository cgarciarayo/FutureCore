package com.empresa.backend.controllers;

import com.empresa.backend.dtos.analysis.DashboardAnalysisResponseDto;
import com.empresa.backend.services.AnalysisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Expone los endpoints de analisis del dashboard.
 */
@RestController
@RequestMapping("/api/analysis")
public class AnalysisController {

    private final AnalysisService analysisService;

    /**
     * Constructor con dependencias.
     *
     * @param analysisService servicio de analisis
     */
    public AnalysisController(AnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    /**
     * Obtiene el analisis completo del dashboard.
     *
     * @return respuesta con los indicadores del dashboard
     */
    @GetMapping("/dashboard")
    public ResponseEntity<DashboardAnalysisResponseDto> getDashboardAnalysis() {
        return ResponseEntity.ok(analysisService.getDashboardAnalysis());
    }
}