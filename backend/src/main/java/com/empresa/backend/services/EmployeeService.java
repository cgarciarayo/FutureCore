package com.empresa.backend.services;

import com.empresa.backend.entities.Employee;
import java.util.List;
import org.springframework.data.domain.Page;

/**
 * Define las operaciones de negocio de empleados.
 */
public interface EmployeeService {

    /**
     * Obtiene los empleados activos paginados.
     *
     * @param page numero de pagina
     * @param size tamano de pagina
     * @return pagina de empleados activos
     */
    Page<Employee> getActiveEmployeesPage(Integer page, Integer size);

    /**
     * Obtiene todos los empleados activos.
     *
     * @return lista de empleados activos
     */
    List<Employee> getAllActiveEmployees();

    /**
     * Obtiene un empleado activo por su identificador.
     *
     * @param id identificador del empleado
     * @return empleado encontrado
     */
    Employee getActiveEmployeeById(Integer id);

    /**
     * Guarda un nuevo empleado.
     *
     * @param employee empleado a guardar
     * @return empleado guardado
     */
    Employee saveEmployee(Employee employee);

    /**
     * Actualiza un empleado existente.
     *
     * @param id identificador del empleado
     * @param employee datos actualizados del empleado
     * @return empleado actualizado
     */
    Employee updateEmployee(Integer id, Employee employee);

    /**
     * Da de baja logica a un empleado.
     *
     * @param id identificador del empleado
     */
    void deactivateEmployee(Integer id);
}