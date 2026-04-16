import apiClient from './axios'

/**
 * Obtiene los empleados activos paginados.
 *
 * @param {number} page numero de pagina
 * @param {number} size tamano de pagina
 * @returns {Promise} respuesta de la API
 */
export function getEmployees(page = 0, size = 5) {
  return apiClient.get('/employees', {
    params: { page, size },
  })
}

/**
 * Obtiene un empleado por id.
 *
 * @param {number} id identificador del empleado
 * @returns {Promise} respuesta de la API
 */
export function getEmployeeById(id) {
  return apiClient.get(`/employees/${id}`)
}

/**
 * Crea un nuevo empleado.
 *
 * @param {object} employeeData datos del empleado
 * @returns {Promise} respuesta de la API
 */
export function createEmployee(employeeData) {
  return apiClient.post('/employees', employeeData)
}

/**
 * Actualiza un empleado existente.
 *
 * @param {number} id identificador del empleado
 * @param {object} employeeData datos actualizados
 * @returns {Promise} respuesta de la API
 */
export function updateEmployee(id, employeeData) {
  return apiClient.put(`/employees/${id}`, employeeData)
}

/**
 * Da de baja lógica a un empleado.
 *
 * @param {number} id identificador del empleado
 * @returns {Promise} respuesta de la API
 */
export function deactivateEmployee(id) {
  return apiClient.patch(`/employees/${id}/deactivate`)
}