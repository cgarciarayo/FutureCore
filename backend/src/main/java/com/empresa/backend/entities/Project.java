package com.empresa.backend.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

/**
 * Representa la entidad de proyecto de la aplicacion.
 */
@Entity
@Table(name = "pr_proyectos")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proyecto")
    private Integer id;

    @Column(name = "tx_descripcion", nullable = false, length = 125)
    private String description;

    @Column(name = "f_inicio", nullable = false)
    private LocalDate startDate;

    @Column(name = "f_fin")
    private LocalDate endDate;

    @Column(name = "f_baja")
    private LocalDate deregistrationDate;

    @Column(name = "tx_lugar", nullable = false, length = 60)
    private String place;

    @Column(name = "tx_observaciones", nullable = false, length = 300)
    private String observations;

    /**
     * Constructor vacio requerido por JPA.
     */
    public Project() {
    }

    /**
     * Obtiene el identificador del proyecto.
     *
     * @return identificador del proyecto
     */
    public Integer getId() {
        return id;
    }

    /**
     * Establece el identificador del proyecto.
     *
     * @param id identificador del proyecto
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtiene la descripcion del proyecto.
     *
     * @return descripcion del proyecto
     */
    public String getDescription() {
        return description;
    }

    /**
     * Establece la descripcion del proyecto.
     *
     * @param description descripcion del proyecto
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Obtiene la fecha de inicio del proyecto.
     *
     * @return fecha de inicio del proyecto
     */
    public LocalDate getStartDate() {
        return startDate;
    }

    /**
     * Establece la fecha de inicio del proyecto.
     *
     * @param startDate fecha de inicio del proyecto
     */
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    /**
     * Obtiene la fecha de finalizacion del proyecto.
     *
     * @return fecha de finalizacion del proyecto
     */
    public LocalDate getEndDate() {
        return endDate;
    }

    /**
     * Establece la fecha de finalizacion del proyecto.
     *
     * @param endDate fecha de finalizacion del proyecto
     */
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    /**
     * Obtiene la fecha de baja del proyecto.
     *
     * @return fecha de baja del proyecto
     */
    public LocalDate getDeregistrationDate() {
        return deregistrationDate;
    }

    /**
     * Establece la fecha de baja del proyecto.
     *
     * @param deregistrationDate fecha de baja del proyecto
     */
    public void setDeregistrationDate(LocalDate deregistrationDate) {
        this.deregistrationDate = deregistrationDate;
    }

    /**
     * Obtiene el lugar del proyecto.
     *
     * @return lugar del proyecto
     */
    public String getPlace() {
        return place;
    }

    /**
     * Establece el lugar del proyecto.
     *
     * @param place lugar del proyecto
     */
    public void setPlace(String place) {
        this.place = place;
    }

    /**
     * Obtiene las observaciones del proyecto.
     *
     * @return observaciones del proyecto
     */
    public String getObservations() {
        return observations;
    }

    /**
     * Establece las observaciones del proyecto.
     *
     * @param observations observaciones del proyecto
     */
    public void setObservations(String observations) {
        this.observations = observations;
    }
}