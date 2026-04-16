package com.empresa.backend.services;

import com.empresa.backend.dtos.analysis.DashboardAnalysisResponseDto;

/**
 * Define las operaciones de analisis para el dashboard.
 */
public interface AnalysisService {

    /**
     * Obtiene el analisis completo del dashboard.
     *
     * @return datos agregados del dashboard
     */
    DashboardAnalysisResponseDto getDashboardAnalysis();
}