package com.empresa.backend.dtos.analysis;

import java.util.List;

/**
 * Agrupa los indicadores de proyectos del dashboard.
 */
public class ProjectsAnalysisDto {

    private Long activeProjects;
    private Long finishedProjects;
    private Long totalProjects;
    private List<LabelValueDto> durationDistribution;
    private List<LabelValueDto> projectsByPlace;

    public ProjectsAnalysisDto() {
    }

    public Long getActiveProjects() {
        return activeProjects;
    }

    public void setActiveProjects(Long activeProjects) {
        this.activeProjects = activeProjects;
    }

    public Long getFinishedProjects() {
        return finishedProjects;
    }

    public void setFinishedProjects(Long finishedProjects) {
        this.finishedProjects = finishedProjects;
    }

    public Long getTotalProjects() {
        return totalProjects;
    }

    public void setTotalProjects(Long totalProjects) {
        this.totalProjects = totalProjects;
    }

    public List<LabelValueDto> getDurationDistribution() {
        return durationDistribution;
    }

    public void setDurationDistribution(List<LabelValueDto> durationDistribution) {
        this.durationDistribution = durationDistribution;
    }

    public List<LabelValueDto> getProjectsByPlace() {
        return projectsByPlace;
    }

    public void setProjectsByPlace(List<LabelValueDto> projectsByPlace) {
        this.projectsByPlace = projectsByPlace;
    }
}