package com.empresa.backend.controllers;

import com.empresa.backend.dtos.request.EmployeeProjectRequestDto;
import com.empresa.backend.dtos.response.EmployeeProjectResponseDto;
import com.empresa.backend.dtos.response.ProjectEmployeeAssignmentResponseDto;
import com.empresa.backend.entities.EmployeeProject;
import com.empresa.backend.mappers.EmployeeProjectMapper;
import com.empresa.backend.services.EmployeeProjectService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para la gestion de asignaciones entre empleados y proyectos.
 */
@RestController
@RequestMapping("/api/assignments")
public class EmployeeProjectController {

    private final EmployeeProjectService employeeProjectService;
    private final EmployeeProjectMapper employeeProjectMapper;

    /**
     * Constructor con dependencias.
     *
     * @param employeeProjectService servicio de asignaciones
     * @param employeeProjectMapper mapper de asignaciones
     */
    public EmployeeProjectController(EmployeeProjectService employeeProjectService,
                                     EmployeeProjectMapper employeeProjectMapper) {
        this.employeeProjectService = employeeProjectService;
        this.employeeProjectMapper = employeeProjectMapper;
    }

    /**
     * Obtiene las asignaciones de un proyecto.
     *
     * @param projectId identificador del proyecto
     * @return lista de asignaciones
     */
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<EmployeeProjectResponseDto>> getAssignmentsByProjectId(@PathVariable Integer projectId) {
        List<EmployeeProject> assignments = employeeProjectService.getAssignmentsByProjectId(projectId);
        List<EmployeeProjectResponseDto> response = employeeProjectMapper.toResponseDtoList(assignments);

        return ResponseEntity.ok(response);
    }

    /**
     * Asigna un empleado a un proyecto.
     *
     * @param requestDto datos de la asignacion
     * @return asignacion creada
     */
    @PostMapping
    public ResponseEntity<EmployeeProjectResponseDto> assignEmployeeToProject(
            @Valid @RequestBody EmployeeProjectRequestDto requestDto) {

        EmployeeProject assignment = employeeProjectService.assignEmployeeToProject(
                requestDto.getProjectId(),
                requestDto.getEmployeeId()
        );

        EmployeeProjectResponseDto response = employeeProjectMapper.toResponseDto(assignment);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Elimina una asignacion entre empleado y proyecto.
     *
     * @param requestDto datos de la asignacion
     * @return respuesta sin contenido
     */
    @DeleteMapping
    public ResponseEntity<Void> unassignEmployeeFromProject(@Valid @RequestBody EmployeeProjectRequestDto requestDto) {
        employeeProjectService.unassignEmployeeFromProject(
                requestDto.getProjectId(),
                requestDto.getEmployeeId()
        );

        return ResponseEntity.noContent().build();
    }
    @GetMapping("/project/{projectId}/employees")
public ResponseEntity<ProjectEmployeeAssignmentResponseDto> getProjectEmployeesAssignmentStatus(
        @PathVariable Integer projectId) {

    ProjectEmployeeAssignmentResponseDto response =
            employeeProjectService.getProjectEmployeesAssignmentStatus(projectId);

    return ResponseEntity.ok(response);
}
}