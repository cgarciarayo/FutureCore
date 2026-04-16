package com.empresa.backend.dtos.analysis;

/**
 * Representa un par etiqueta-valor para graficas y contadores.
 */
public class LabelValueDto {

    private String label;
    private Long value;

    /**
     * Constructor vacio.
     */
    public LabelValueDto() {
    }

    /**
     * Constructor con parametros.
     *
     * @param label etiqueta
     * @param value valor numerico
     */
    public LabelValueDto(String label, Long value) {
        this.label = label;
        this.value = value;
    }

    /**
     * Obtiene la etiqueta.
     *
     * @return etiqueta
     */
    public String getLabel() {
        return label;
    }

    /**
     * Establece la etiqueta.
     *
     * @param label etiqueta
     */
    public void setLabel(String label) {
        this.label = label;
    }

    /**
     * Obtiene el valor.
     *
     * @return valor
     */
    public Long getValue() {
        return value;
    }

    /**
     * Establece el valor.
     *
     * @param value valor
     */
    public void setValue(Long value) {
        this.value = value;
    }
}