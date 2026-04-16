package com.empresa.backend.services.impl;

import com.empresa.backend.dtos.response.ProjectEmployeeAssignmentItemResponseDto;
import com.empresa.backend.dtos.response.ProjectEmployeeAssignmentResponseDto;
import com.empresa.backend.entities.Employee;
import com.empresa.backend.entities.EmployeeProject;
import com.empresa.backend.entities.Project;
import com.empresa.backend.exceptions.BusinessException;
import com.empresa.backend.repositories.EmployeeProjectRepository;
import com.empresa.backend.services.EmployeeProjectService;
import com.empresa.backend.services.EmployeeService;
import com.empresa.backend.services.ProjectService;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementa la logica de negocio de asignacion entre empleados y proyectos.
 */
@Service
@Transactional
public class EmployeeProjectServiceImpl implements EmployeeProjectService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmployeeProjectServiceImpl.class);

    private final EmployeeProjectRepository employeeProjectRepository;
    private final EmployeeService employeeService;
    private final ProjectService projectService;

    /**
     * Constructor con dependencias.
     *
     * @param employeeProjectRepository repositorio de asignaciones
     * @param employeeService servicio de empleados
     * @param projectService servicio de proyectos
     */
    public EmployeeProjectServiceImpl(EmployeeProjectRepository employeeProjectRepository,
                                      EmployeeService employeeService,
                                      ProjectService projectService) {
        this.employeeProjectRepository = employeeProjectRepository;
        this.employeeService = employeeService;
        this.projectService = projectService;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<EmployeeProject> getAssignmentsByProjectId(Integer projectId) {
        LOGGER.info("Voy a obtener las asignaciones del proyecto con id {}", projectId);
        projectService.getActiveProjectById(projectId);
        return employeeProjectRepository.findByProjectId(projectId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public EmployeeProject assignEmployeeToProject(Integer projectId, Integer employeeId) {
        LOGGER.info("Voy a asignar el empleado {} al proyecto {}", employeeId, projectId);

        Project project = projectService.getActiveProjectById(projectId);
        Employee employee = employeeService.getActiveEmployeeById(employeeId);

        boolean assignmentExists = employeeProjectRepository.findByProjectId(projectId)
                .stream()
                .anyMatch(assignment -> assignment.getEmployeeId().equals(employeeId));

        if (assignmentExists) {
            LOGGER.warn("No puedo asignar el empleado {} al proyecto {} porque la asignacion ya existe",
                    employeeId, projectId);
            throw new BusinessException("La asignacion entre el empleado y el proyecto ya existe");
        }

        EmployeeProject employeeProject = new EmployeeProject();
        employeeProject.setProjectId(project.getId());
        employeeProject.setEmployeeId(employee.getId());
        employeeProject.setRegistrationDate(LocalDate.now());

        EmployeeProject savedAssignment = employeeProjectRepository.save(employeeProject);
        LOGGER.info("He guardado correctamente la asignacion empleado {} - proyecto {}",
                employeeId, projectId);

        return savedAssignment;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void unassignEmployeeFromProject(Integer projectId, Integer employeeId) {
        LOGGER.info("Voy a desasignar el empleado {} del proyecto {}", employeeId, projectId);

        projectService.getActiveProjectById(projectId);
        employeeService.getActiveEmployeeById(employeeId);

        boolean assignmentExists = employeeProjectRepository.findByProjectId(projectId)
                .stream()
                .anyMatch(assignment -> assignment.getEmployeeId().equals(employeeId));

        if (!assignmentExists) {
            LOGGER.warn("No puedo desasignar el empleado {} del proyecto {} porque la asignacion no existe",
                    employeeId, projectId);
            throw new BusinessException("No existe la asignacion indicada entre el empleado y el proyecto");
        }

        employeeProjectRepository.deleteByProjectIdAndEmployeeId(projectId, employeeId);

        LOGGER.info("He eliminado correctamente la asignacion empleado {} - proyecto {}",
                employeeId, projectId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public ProjectEmployeeAssignmentResponseDto getProjectEmployeesAssignmentStatus(Integer projectId) {
        LOGGER.info("Voy a obtener el estado de asignacion de empleados para el proyecto {}", projectId);

        Project project = projectService.getActiveProjectById(projectId);
        List<Employee> activeEmployees = employeeService.getAllActiveEmployees();
        List<EmployeeProject> assignments = employeeProjectRepository.findByProjectId(projectId);

        Set<Integer> assignedEmployeeIds = assignments.stream()
                .map(EmployeeProject::getEmployeeId)
                .collect(Collectors.toSet());

        List<ProjectEmployeeAssignmentItemResponseDto> employeeItems = activeEmployees.stream()
                .map(employee -> {
                    ProjectEmployeeAssignmentItemResponseDto item = new ProjectEmployeeAssignmentItemResponseDto();
                    item.setEmployeeId(employee.getId());
                    item.setFullName(String.join(" ",
                            employee.getName(),
                            employee.getFirstSurname(),
                            employee.getSecondSurname()));
                    item.setAssigned(assignedEmployeeIds.contains(employee.getId()));
                    return item;
                })
                .toList();

        ProjectEmployeeAssignmentResponseDto response = new ProjectEmployeeAssignmentResponseDto();
        response.setProjectId(project.getId());
        response.setProjectDescription(project.getDescription());
        response.setEmployees(employeeItems);

        return response;
    }
}