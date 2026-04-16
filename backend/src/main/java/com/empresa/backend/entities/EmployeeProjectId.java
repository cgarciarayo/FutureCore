package com.empresa.backend.entities;

import java.io.Serializable;
import java.util.Objects;

/**
 * Representa la clave compuesta de la entidad EmployeeProject.
 */
public class EmployeeProjectId implements Serializable {

    private Integer projectId;
    private Integer employeeId;

    /**
     * Constructor vacio requerido por JPA.
     */
    public EmployeeProjectId() {
    }

    /**
     * Obtiene el identificador del proyecto.
     *
     * @return identificador del proyecto
     */
    public Integer getProjectId() {
        return projectId;
    }

    /**
     * Establece el identificador del proyecto.
     *
     * @param projectId identificador del proyecto
     */
    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    /**
     * Obtiene el identificador del empleado.
     *
     * @return identificador del empleado
     */
    public Integer getEmployeeId() {
        return employeeId;
    }

    /**
     * Establece el identificador del empleado.
     *
     * @param employeeId identificador del empleado
     */
    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    /**
     * Compara dos claves compuestas.
     *
     * @param object objeto a comparar
     * @return true si ambas claves son iguales
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof EmployeeProjectId that)) {
            return false;
        }
        return Objects.equals(projectId, that.projectId)
                && Objects.equals(employeeId, that.employeeId);
    }

    /**
     * Genera el hash de la clave compuesta.
     *
     * @return hash de la clave compuesta
     */
    @Override
    public int hashCode() {
        return Objects.hash(projectId, employeeId);
    }
}