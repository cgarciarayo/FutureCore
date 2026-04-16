package com.empresa.backend.repositories;

import com.empresa.backend.entities.EmployeeProject;
import com.empresa.backend.entities.EmployeeProjectId;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de acceso a datos para la entidad EmployeeProject.
 */
@Repository
public interface EmployeeProjectRepository extends JpaRepository<EmployeeProject, EmployeeProjectId> {

    /**
     * Obtiene todas las asignaciones de un proyecto.
     *
     * @param projectId identificador del proyecto
     * @return lista de asignaciones del proyecto
     */
    List<EmployeeProject> findByProjectId(Integer projectId);

    /**
     * Obtiene todas las asignaciones de un empleado.
     *
     * @param employeeId identificador del empleado
     * @return lista de asignaciones del empleado
     */
    List<EmployeeProject> findByEmployeeId(Integer employeeId);

    /**
     * Comprueba si existe alguna asignacion para el empleado indicado.
     *
     * @param employeeId identificador del empleado
     * @return true si el empleado tiene asignaciones
     */
    boolean existsByEmployeeId(Integer employeeId);

    /**
     * Comprueba si existe alguna asignacion para el proyecto indicado.
     *
     * @param projectId identificador del proyecto
     * @return true si el proyecto tiene asignaciones
     */
    boolean existsByProjectId(Integer projectId);

    /**
     * Elimina una asignacion concreta entre empleado y proyecto.
     *
     * @param projectId identificador del proyecto
     * @param employeeId identificador del empleado
     */
    void deleteByProjectIdAndEmployeeId(Integer projectId, Integer employeeId);
}