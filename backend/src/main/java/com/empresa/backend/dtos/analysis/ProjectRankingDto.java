package com.empresa.backend.dtos.analysis;

/**
 * Representa un proyecto dentro de un ranking del dashboard.
 */
public class ProjectRankingDto {

    private Integer id;
    private String description;
    private Long totalEmployees;

    /**
     * Constructor vacio.
     */
    public ProjectRankingDto() {
    }

    /**
     * Obtiene el identificador del proyecto.
     *
     * @return id del proyecto
     */
    public Integer getId() {
        return id;
    }

    /**
     * Establece el identificador del proyecto.
     *
     * @param id id del proyecto
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtiene la descripcion del proyecto.
     *
     * @return descripcion
     */
    public String getDescription() {
        return description;
    }

    /**
     * Establece la descripcion del proyecto.
     *
     * @param description descripcion
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Obtiene el total de empleados asignados.
     *
     * @return total de empleados
     */
    public Long getTotalEmployees() {
        return totalEmployees;
    }

    /**
     * Establece el total de empleados asignados.
     *
     * @param totalEmployees total de empleados
     */
    public void setTotalEmployees(Long totalEmployees) {
        this.totalEmployees = totalEmployees;
    }
}