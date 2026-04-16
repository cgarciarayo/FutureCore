package com.empresa.backend.dtos.response;

import java.time.LocalDate;

/**
 * Representa la respuesta de una asignacion entre empleado y proyecto.
 */
public class EmployeeProjectResponseDto {

    private Integer projectId;
    private Integer employeeId;
    private LocalDate registrationDate;

    /**
     * Constructor vacio.
     */
    public EmployeeProjectResponseDto() {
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

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }
}