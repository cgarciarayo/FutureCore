package com.empresa.backend.services.impl;

import com.empresa.backend.entities.Project;
import com.empresa.backend.exceptions.BusinessException;
import com.empresa.backend.exceptions.ResourceNotFoundException;
import com.empresa.backend.repositories.EmployeeProjectRepository;
import com.empresa.backend.repositories.ProjectRepository;
import com.empresa.backend.services.ProjectService;
import java.time.LocalDate;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementa la logica de negocio de proyectos.
 */
@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ProjectServiceImpl.class);

    private final ProjectRepository projectRepository;
    private final EmployeeProjectRepository employeeProjectRepository;

    /**
     * Constructor con dependencias.
     *
     * @param projectRepository repositorio de proyectos
     * @param employeeProjectRepository repositorio de asignaciones
     */
    public ProjectServiceImpl(ProjectRepository projectRepository,
                              EmployeeProjectRepository employeeProjectRepository) {
        this.projectRepository = projectRepository;
        this.employeeProjectRepository = employeeProjectRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public Page<Project> getActiveProjectsPage(Integer page, Integer size) {
        LOGGER.info("Voy a obtener la pagina {} de proyectos activos con tamaño {}", page, size);
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "id"));
        return projectRepository.findByDeregistrationDateIsNull(pageRequest);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<Project> getAllActiveProjects() {
        LOGGER.info("Voy a obtener todos los proyectos activos");
        return projectRepository.findByDeregistrationDateIsNullOrderByIdAsc();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public Project getActiveProjectById(Integer id) {
        LOGGER.info("Voy a obtener el proyecto activo con id {}", id);
        return projectRepository.findByIdAndDeregistrationDateIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No existe un proyecto activo con el id indicado"
                ));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Project saveProject(Project project) {
        LOGGER.info("Voy a guardar un nuevo proyecto con descripcion {}", project.getDescription());

        if (project.getEndDate() != null && project.getEndDate().isBefore(project.getStartDate())) {
            LOGGER.warn("No puedo guardar el proyecto porque la fecha de fin es anterior a la fecha de inicio");
            throw new BusinessException("La fecha de finalizacion no puede ser anterior a la fecha de inicio");
        }

        Project savedProject = projectRepository.save(project);
        LOGGER.info("He guardado correctamente el proyecto con id {}", savedProject.getId());

        return savedProject;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Project updateProject(Integer id, Project project) {
        LOGGER.info("Voy a actualizar el proyecto con id {}", id);

        if (project.getEndDate() != null && project.getEndDate().isBefore(project.getStartDate())) {
            LOGGER.warn("No puedo actualizar el proyecto porque la fecha de fin es anterior a la fecha de inicio");
            throw new BusinessException("La fecha de finalizacion no puede ser anterior a la fecha de inicio");
        }

        Project existingProject = getActiveProjectById(id);

        existingProject.setDescription(project.getDescription());
        existingProject.setStartDate(project.getStartDate());
        existingProject.setEndDate(project.getEndDate());
        existingProject.setPlace(project.getPlace());
        existingProject.setObservations(project.getObservations());

        Project updatedProject = projectRepository.save(existingProject);
        LOGGER.info("He actualizado correctamente el proyecto con id {}", updatedProject.getId());

        return updatedProject;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deactivateProject(Integer id) {
        LOGGER.info("Voy a dar de baja al proyecto con id {}", id);

        Project project = getActiveProjectById(id);

        if (employeeProjectRepository.existsByProjectId(id)) {
            LOGGER.warn("No puedo dar de baja el proyecto con id {} porque tiene empleados asignados", id);
            throw new BusinessException(
                    "No se puede dar de baja el proyecto " + project.getDescription()
                            + " porque tiene asignado al menos un recurso"
            );
        }

        project.setDeregistrationDate(LocalDate.now());
        projectRepository.save(project);

        LOGGER.info("He dado de baja correctamente al proyecto con id {}", id);
    }
}