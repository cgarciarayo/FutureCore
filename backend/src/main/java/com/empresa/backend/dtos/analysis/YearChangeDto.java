package com.empresa.backend.dtos.analysis;

/**
 * Representa una variacion anual de empleados.
 */
public class YearChangeDto {

    private Integer year;
    private Long value;

    /**
     * Constructor vacio.
     */
    public YearChangeDto() {
    }

    /**
     * Constructor con parametros.
     *
     * @param year año
     * @param value variacion
     */
    public YearChangeDto(Integer year, Long value) {
        this.year = year;
        this.value = value;
    }

    /**
     * Obtiene el año.
     *
     * @return año
     */
    public Integer getYear() {
        return year;
    }

    /**
     * Establece el año.
     *
     * @param year año
     */
    public void setYear(Integer year) {
        this.year = year;
    }

    /**
     * Obtiene la variacion.
     *
     * @return variacion
     */
    public Long getValue() {
        return value;
    }

    /**
     * Establece la variacion.
     *
     * @param value variacion
     */
    public void setValue(Long value) {
        this.value = value;
    }
}