package com.empresa.backend.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.time.LocalDate;

/**
 * Representa la relacion entre empleados y proyectos.
 */
@Entity
@Table(name = "pr_empleados_proyecto")
@IdClass(EmployeeProjectId.class)
public class EmployeeProject {

    @Id
    @Column(name = "id_proyecto", nullable = false)
    private Integer projectId;

    @Id
    @Column(name = "id_empleado", nullable = false)
    private Integer employeeId;

    @Column(name = "f_alta", nullable = false)
    private LocalDate registrationDate;

    /**
     * Constructor vacio requerido por JPA.
     */
    public EmployeeProject() {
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
     * Obtiene la fecha de alta de la asignacion.
     *
     * @return fecha de alta de la asignacion
     */
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    /**
     * Establece la fecha de alta de la asignacion.
     *
     * @param registrationDate fecha de alta de la asignacion
     */
    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }
}