package com.empresa.backend.dtos.response;

/**
 * Representa un empleado mostrado en la pantalla de asignacion de proyectos.
 */
public class ProjectEmployeeAssignmentItemResponseDto {

    private Integer employeeId;
    private String fullName;
    private boolean assigned;

    /**
     * Constructor vacio.
     */
    public ProjectEmployeeAssignmentItemResponseDto() {
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public boolean isAssigned() {
        return assigned;
    }

    public void setAssigned(boolean assigned) {
        this.assigned = assigned;
    }
}