package com.empresa.backend.dtos.response;

import java.time.LocalDate;

/**
 * Representa la respuesta de proyecto que devuelve la API.
 */
public class ProjectResponseDto {

    private Integer id;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate deregistrationDate;
    private String place;
    private String observations;

    /**
     * Constructor vacio.
     */
    public ProjectResponseDto() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public LocalDate getDeregistrationDate() {
        return deregistrationDate;
    }

    public void setDeregistrationDate(LocalDate deregistrationDate) {
        this.deregistrationDate = deregistrationDate;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }
}