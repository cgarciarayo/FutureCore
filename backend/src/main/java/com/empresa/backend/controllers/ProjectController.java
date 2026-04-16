package com.empresa.backend.controllers;

import com.empresa.backend.dtos.request.ProjectRequestDto;
import com.empresa.backend.dtos.response.ProjectPageResponseDto;
import com.empresa.backend.dtos.response.ProjectResponseDto;
import com.empresa.backend.entities.Project;
import com.empresa.backend.mappers.ProjectMapper;
import com.empresa.backend.services.ProjectService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para la gestion de proyectos.
 */
@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final ProjectMapper projectMapper;

    /**
     * Constructor con dependencias.
     *
     * @param projectService servicio de proyectos
     * @param projectMapper mapper de proyectos
     */
    public ProjectController(ProjectService projectService, ProjectMapper projectMapper) {
        this.projectService = projectService;
        this.projectMapper = projectMapper;
    }

    /**
     * Obtiene los proyectos activos paginados.
     *
     * @param page numero de pagina
     * @param size tamano de pagina
     * @return pagina de proyectos activos
     */
    @GetMapping
    public ResponseEntity<ProjectPageResponseDto> getActiveProjectsPage(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size) {

        Page<Project> projectPage = projectService.getActiveProjectsPage(page, size);
        ProjectPageResponseDto response = projectMapper.toPageResponseDto(projectPage);

        return ResponseEntity.ok(response);
    }

    /**
     * Obtiene un proyecto activo por su identificador.
     *
     * @param id identificador del proyecto
     * @return proyecto encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponseDto> getActiveProjectById(@PathVariable Integer id) {
        Project project = projectService.getActiveProjectById(id);
        ProjectResponseDto response = projectMapper.toResponseDto(project);

        return ResponseEntity.ok(response);
    }

    /**
     * Guarda un nuevo proyecto.
     *
     * @param projectRequestDto datos del proyecto
     * @return proyecto guardado
     */
    @PostMapping
    public ResponseEntity<ProjectResponseDto> saveProject(@Valid @RequestBody ProjectRequestDto projectRequestDto) {
        Project project = projectMapper.toEntity(projectRequestDto);
        Project savedProject = projectService.saveProject(project);
        ProjectResponseDto response = projectMapper.toResponseDto(savedProject);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Actualiza un proyecto existente.
     *
     * @param id identificador del proyecto
     * @param projectRequestDto datos actualizados del proyecto
     * @return proyecto actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponseDto> updateProject(@PathVariable Integer id,
                                                            @Valid @RequestBody ProjectRequestDto projectRequestDto) {
        Project project = projectMapper.toEntity(projectRequestDto);
        Project updatedProject = projectService.updateProject(id, project);
        ProjectResponseDto response = projectMapper.toResponseDto(updatedProject);

        return ResponseEntity.ok(response);
    }

    /**
     * Da de baja logica a un proyecto.
     *
     * @param id identificador del proyecto
     * @return respuesta sin contenido
     */
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateProject(@PathVariable Integer id) {
        projectService.deactivateProject(id);
        return ResponseEntity.noContent().build();
    }
}