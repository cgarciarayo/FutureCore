import apiClient from './axios'

/**
 * Obtiene la información de asignación de empleados para un proyecto.
 *
 * @param {number} projectId identificador del proyecto
 * @returns {Promise} respuesta de la API
 */
export function getProjectEmployeesAssignmentStatus(projectId) {
  return apiClient.get(`/assignments/project/${projectId}/employees`)
}

/**
 * Asigna un empleado a un proyecto.
 *
 * @param {number} projectId identificador del proyecto
 * @param {number} employeeId identificador del empleado
 * @returns {Promise} respuesta de la API
 */
export function assignEmployeeToProject(projectId, employeeId) {
  return apiClient.post('/assignments', {
    projectId,
    employeeId,
  })
}

/**
 * Elimina la asignación de un empleado a un proyecto.
 *
 * @param {number} projectId identificador del proyecto
 * @param {number} employeeId identificador del empleado
 * @returns {Promise} respuesta de la API
 */
export function unassignEmployeeFromProject(projectId, employeeId) {
  return apiClient.delete('/assignments', {
    data: {
      projectId,
      employeeId,
    },
  })
}