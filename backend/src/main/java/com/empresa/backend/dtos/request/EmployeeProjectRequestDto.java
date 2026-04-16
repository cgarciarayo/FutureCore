package com.empresa.backend.dtos.request;

import jakarta.validation.constraints.NotNull;

/**
 * Representa la peticion de asignacion entre empleado y proyecto.
 */
public class EmployeeProjectRequestDto {

    @NotNull(message = "El identificador del proyecto es obligatorio")
    private Integer projectId;

    @NotNull(message = "El identificador del empleado es obligatorio")
    private Integer employeeId;

    /**
     * Constructor vacio.
     */
    public EmployeeProjectRequestDto() {
    }

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }
}