package com.empresa.backend.services;

import com.empresa.backend.dtos.response.ProjectEmployeeAssignmentResponseDto;
import com.empresa.backend.entities.EmployeeProject;
import java.util.List;

/**
 * Define las operaciones de negocio de asignacion entre empleados y proyectos.
 */
public interface EmployeeProjectService {

    /**
     * Obtiene las asignaciones de un proyecto.
     *
     * @param projectId identificador del proyecto
     * @return lista de asignaciones
     */
    List<EmployeeProject> getAssignmentsByProjectId(Integer projectId);

    /**
     * Asigna un empleado a un proyecto.
     *
     * @param projectId identificador del proyecto
     * @param employeeId identificador del empleado
     * @return asignacion creada
     */
    EmployeeProject assignEmployeeToProject(Integer projectId, Integer employeeId);

    /**
     * Elimina la asignacion de un empleado a un proyecto.
     *
     * @param projectId identificador del proyecto
     * @param employeeId identificador del empleado
     */
    void unassignEmployeeFromProject(Integer projectId, Integer employeeId);

    /**
     * Obtiene el estado de asignacion de todos los empleados activos para un proyecto.
     *
     * @param projectId identificador del proyecto
     * @return respuesta completa para la pantalla de asignacion
     */
    ProjectEmployeeAssignmentResponseDto getProjectEmployeesAssignmentStatus(Integer projectId);
}