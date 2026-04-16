package com.empresa.backend.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

/**
 * Representa la peticion de alta o edicion de proyecto.
 */
public class ProjectRequestDto {

    @NotBlank(message = "La descripcion es obligatoria")
    @Size(max = 125, message = "La descripcion no puede tener mas de 125 caracteres")
    private String description;

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate startDate;

    private LocalDate endDate;

    @NotBlank(message = "El lugar es obligatorio")
    @Size(max = 60, message = "El lugar no puede tener mas de 60 caracteres")
    private String place;

    @NotBlank(message = "Las observaciones son obligatorias")
    @Size(max = 300, message = "Las observaciones no pueden tener mas de 300 caracteres")
    private String observations;

    /**
     * Constructor vacio.
     */
    public ProjectRequestDto() {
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