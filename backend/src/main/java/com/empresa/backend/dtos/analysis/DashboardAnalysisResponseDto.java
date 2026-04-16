package com.empresa.backend.dtos.analysis;

/**
 * Representa la respuesta global del dashboard de analisis.
 */
public class DashboardAnalysisResponseDto {

    private EmployeesAnalysisDto employees;
    private ProjectsAnalysisDto projects;
    private EmployeesProjectsAnalysisDto employeesProjects;

    public DashboardAnalysisResponseDto() {
    }

    public EmployeesAnalysisDto getEmployees() {
        return employees;
    }

    public void setEmployees(EmployeesAnalysisDto employees) {
        this.employees = employees;
    }

    public ProjectsAnalysisDto getProjects() {
        return projects;
    }

    public void setProjects(ProjectsAnalysisDto projects) {
        this.projects = projects;
    }

    public EmployeesProjectsAnalysisDto getEmployeesProjects() {
        return employeesProjects;
    }

    public void setEmployeesProjects(EmployeesProjectsAnalysisDto employeesProjects) {
        this.employeesProjects = employeesProjects;
    }
}