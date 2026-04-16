package com.empresa.backend.mappers;

import com.empresa.backend.dtos.request.ProjectRequestDto;
import com.empresa.backend.dtos.response.ProjectPageResponseDto;
import com.empresa.backend.dtos.response.ProjectResponseDto;
import com.empresa.backend.entities.Project;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

/**
 * Realiza la conversion entre la entidad Project y sus DTOs.
 */
@Component
public class ProjectMapper {

    /**
     * Convierte una entidad Project en un DTO de respuesta.
     *
     * @param project entidad de proyecto
     * @return DTO de respuesta de proyecto
     */
    public ProjectResponseDto toResponseDto(Project project) {
        ProjectResponseDto projectResponseDto = new ProjectResponseDto();
        projectResponseDto.setId(project.getId());
        projectResponseDto.setDescription(project.getDescription());
        projectResponseDto.setStartDate(project.getStartDate());
        projectResponseDto.setEndDate(project.getEndDate());
        projectResponseDto.setDeregistrationDate(project.getDeregistrationDate());
        projectResponseDto.setPlace(project.getPlace());
        projectResponseDto.setObservations(project.getObservations());

        return projectResponseDto;
    }

    /**
     * Convierte un DTO de peticion en una entidad Project.
     *
     * @param projectRequestDto DTO de peticion de proyecto
     * @return entidad Project
     */
    public Project toEntity(ProjectRequestDto projectRequestDto) {
        Project project = new Project();
        project.setDescription(projectRequestDto.getDescription());
        project.setStartDate(projectRequestDto.getStartDate());
        project.setEndDate(projectRequestDto.getEndDate());
        project.setPlace(projectRequestDto.getPlace());
        project.setObservations(projectRequestDto.getObservations());

        return project;
    }

    /**
     * Convierte una lista de entidades Project en una lista de DTOs de respuesta.
     *
     * @param projects lista de entidades Project
     * @return lista de DTOs de respuesta
     */
    public List<ProjectResponseDto> toResponseDtoList(List<Project> projects) {
        return projects.stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    /**
     * Convierte una pagina de proyectos en una respuesta paginada.
     *
     * @param projectPage pagina de proyectos
     * @return respuesta paginada
     */
    public ProjectPageResponseDto toPageResponseDto(Page<Project> projectPage) {
        ProjectPageResponseDto response = new ProjectPageResponseDto();
        response.setContent(toResponseDtoList(projectPage.getContent()));
        response.setPage(projectPage.getNumber());
        response.setSize(projectPage.getSize());
        response.setTotalElements(projectPage.getTotalElements());
        response.setTotalPages(projectPage.getTotalPages());
        response.setFirst(projectPage.isFirst());
        response.setLast(projectPage.isLast());

        return response;
    }
}