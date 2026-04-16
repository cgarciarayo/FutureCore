import apiClient from './axios'

/**
 * Obtiene los proyectos activos paginados.
 *
 * @param {number} page numero de pagina
 * @param {number} size tamano de pagina
 * @returns {Promise} respuesta de la API
 */
export function getProjects(page = 0, size = 5) {
  return apiClient.get('/projects', {
    params: { page, size },
  })
}

/**
 * Obtiene un proyecto por id.
 *
 * @param {number} id identificador del proyecto
 * @returns {Promise} respuesta de la API
 */
export function getProjectById(id) {
  return apiClient.get(`/projects/${id}`)
}

/**
 * Crea un nuevo proyecto.
 *
 * @param {object} projectData datos del proyecto
 * @returns {Promise} respuesta de la API
 */
export function createProject(projectData) {
  return apiClient.post('/projects', projectData)
}

/**
 * Actualiza un proyecto existente.
 *
 * @param {number} id identificador del proyecto
 * @param {object} projectData datos actualizados
 * @returns {Promise} respuesta de la API
 */
export function updateProject(id, projectData) {
  return apiClient.put(`/projects/${id}`, projectData)
}

/**
 * Da de baja lógica a un proyecto.
 *
 * @param {number} id identificador del proyecto
 * @returns {Promise} respuesta de la API
 */
export function deactivateProject(id) {
  return apiClient.patch(`/projects/${id}/deactivate`)
}