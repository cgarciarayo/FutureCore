package com.empresa.backend.dtos.analysis;

import java.util.List;

/**
 * Agrupa los indicadores mixtos de empleados y proyectos.
 */
public class EmployeesProjectsAnalysisDto {

    private List<LabelValueDto> projectsPerEmployeeDistribution;
    private List<ProjectRankingDto> topProjectsByEmployees;
    private List<String> projectsWithoutAssignments;

    public EmployeesProjectsAnalysisDto() {
    }

    public List<LabelValueDto> getProjectsPerEmployeeDistribution() {
        return projectsPerEmployeeDistribution;
    }

    public void setProjectsPerEmployeeDistribution(List<LabelValueDto> projectsPerEmployeeDistribution) {
        this.projectsPerEmployeeDistribution = projectsPerEmployeeDistribution;
    }

    public List<ProjectRankingDto> getTopProjectsByEmployees() {
        return topProjectsByEmployees;
    }

    public void setTopProjectsByEmployees(List<ProjectRankingDto> topProjectsByEmployees) {
        this.topProjectsByEmployees = topProjectsByEmployees;
    }

    public List<String> getProjectsWithoutAssignments() {
        return projectsWithoutAssignments;
    }

    public void setProjectsWithoutAssignments(List<String> projectsWithoutAssignments) {
        this.projectsWithoutAssignments = projectsWithoutAssignments;
    }
}