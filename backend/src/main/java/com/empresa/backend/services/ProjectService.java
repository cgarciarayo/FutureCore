package com.empresa.backend.services;

import com.empresa.backend.entities.Project;
import java.util.List;
import org.springframework.data.domain.Page;

/**
 * Define las operaciones de negocio de proyectos.
 */
public interface ProjectService {

    /**
     * Obtiene los proyectos activos paginados.
     *
     * @param page numero de pagina
     * @param size tamano de pagina
     * @return pagina de proyectos activos
     */
    Page<Project> getActiveProjectsPage(Integer page, Integer size);

    /**
     * Obtiene todos los proyectos activos.
     *
     * @return lista de proyectos activos
     */
    List<Project> getAllActiveProjects();

    /**
     * Obtiene un proyecto activo por su identificador.
     *
     * @param id identificador del proyecto
     * @return proyecto encontrado
     */
    Project getActiveProjectById(Integer id);

    /**
     * Guarda un nuevo proyecto.
     *
     * @param project proyecto a guardar
     * @return proyecto guardado
     */
    Project saveProject(Project project);

    /**
     * Actualiza un proyecto existente.
     *
     * @param id identificador del proyecto
     * @param project datos actualizados del proyecto
     * @return proyecto actualizado
     */
    Project updateProject(Integer id, Project project);

    /**
     * Da de baja logica a un proyecto.
     *
     * @param id identificador del proyecto
     */
    void deactivateProject(Integer id);
}