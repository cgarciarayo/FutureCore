package com.empresa.backend.repositories;

import com.empresa.backend.entities.Project;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de acceso a datos para la entidad Project.
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Integer> {

    /**
     * Obtiene los proyectos activos paginados.
     *
     * @param pageable configuracion de paginacion
     * @return pagina de proyectos activos
     */
    Page<Project> findByDeregistrationDateIsNull(Pageable pageable);

    /**
     * Obtiene todos los proyectos activos ordenados por identificador ascendente.
     *
     * @return lista de proyectos activos
     */
    List<Project> findByDeregistrationDateIsNullOrderByIdAsc();

    /**
     * Busca un proyecto activo por su identificador.
     *
     * @param id identificador del proyecto
     * @return proyecto activo encontrado
     */
    Optional<Project> findByIdAndDeregistrationDateIsNull(Integer id);

    /**
     * Obtiene los proyectos cuyos identificadores se reciben en la coleccion.
     *
     * @param ids identificadores de proyectos
     * @return lista de proyectos encontrados
     */
    List<Project> findByIdIn(Collection<Integer> ids);
}