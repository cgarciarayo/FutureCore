import apiClient from './axios'

/**
 * Obtiene el analisis completo del dashboard.
 *
 * @returns {Promise<Object>} respuesta con los datos del dashboard
 */
export function getDashboardAnalysis() {
  return apiClient.get('/analysis/dashboard')
}