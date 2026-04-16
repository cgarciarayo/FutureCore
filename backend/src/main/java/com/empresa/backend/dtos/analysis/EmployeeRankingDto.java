package com.empresa.backend.dtos.analysis;

/**
 * Representa un empleado dentro de un ranking del dashboard.
 */
public class EmployeeRankingDto {

    private Integer id;
    private String fullName;
    private Long years;

    /**
     * Constructor vacio.
     */
    public EmployeeRankingDto() {
    }

    /**
     * Obtiene el identificador.
     *
     * @return id del empleado
     */
    public Integer getId() {
        return id;
    }

    /**
     * Establece el identificador.
     *
     * @param id id del empleado
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre completo.
     *
     * @return nombre completo
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Establece el nombre completo.
     *
     * @param fullName nombre completo
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * Obtiene los años asociados al ranking.
     *
     * @return años
     */
    public Long getYears() {
        return years;
    }

    /**
     * Establece los años asociados al ranking.
     *
     * @param years años
     */
    public void setYears(Long years) {
        this.years = years;
    }
}