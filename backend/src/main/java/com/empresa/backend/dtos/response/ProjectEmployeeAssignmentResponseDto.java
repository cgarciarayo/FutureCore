package com.empresa.backend.dtos.response;

import java.util.List;

/**
 * Representa la respuesta de la pantalla de asignacion de empleados a un proyecto.
 */
public class ProjectEmployeeAssignmentResponseDto {

    private Integer projectId;
    private String projectDescription;
    private List<ProjectEmployeeAssignmentItemResponseDto> employees;

    /**
     * Constructor vacio.
     */
    public ProjectEmployeeAssignmentResponseDto() {
    }

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public String getProjectDescription() {
        return projectDescription;
    }

    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }

    public List<ProjectEmployeeAssignmentItemResponseDto> getEmployees() {
        return employees;
    }

    public void setEmployees(List<ProjectEmployeeAssignmentItemResponseDto> employees) {
        this.employees = employees;
    }
}