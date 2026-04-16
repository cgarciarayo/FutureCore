package com.empresa.backend.dtos.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

/**
 * Representa la peticion de alta o edicion de empleado.
 */
public class EmployeeRequestDto {

    @NotBlank(message = "El nif es obligatorio")
    @Size(max = 9, message = "El nif no puede tener mas de 9 caracteres")
    private String nif;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 30, message = "El nombre no puede tener mas de 30 caracteres")
    private String name;

    @NotBlank(message = "El primer apellido es obligatorio")
    @Size(max = 40, message = "El primer apellido no puede tener mas de 40 caracteres")
    private String firstSurname;

    @NotBlank(message = "El segundo apellido es obligatorio")
    @Size(max = 40, message = "El segundo apellido no puede tener mas de 40 caracteres")
    private String secondSurname;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    private LocalDate birthDate;

    @NotBlank(message = "El primer telefono es obligatorio")
    @Size(max = 12, message = "El primer telefono no puede tener mas de 12 caracteres")
    private String primaryPhone;

    @NotBlank(message = "El segundo telefono es obligatorio")
    @Size(max = 12, message = "El segundo telefono no puede tener mas de 12 caracteres")
    private String secondaryPhone;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene un formato valido")
    @Size(max = 100, message = "El email no puede tener mas de 100 caracteres")
    private String email;

    @NotNull(message = "La fecha de alta es obligatoria")
    private LocalDate registrationDate;

    @NotBlank(message = "El estado civil es obligatorio")
    @Pattern(regexp = "S|C", message = "El estado civil solo puede ser S o C")
    private String maritalStatus;

    @NotBlank(message = "La formacion universitaria es obligatoria")
    @Pattern(regexp = "S|N", message = "La formacion universitaria solo puede ser S o N")
    private String universityEducation;

    /**
     * Constructor vacio.
     */
    public EmployeeRequestDto() {
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFirstSurname() {
        return firstSurname;
    }

    public void setFirstSurname(String firstSurname) {
        this.firstSurname = firstSurname;
    }

    public String getSecondSurname() {
        return secondSurname;
    }

    public void setSecondSurname(String secondSurname) {
        this.secondSurname = secondSurname;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getPrimaryPhone() {
        return primaryPhone;
    }

    public void setPrimaryPhone(String primaryPhone) {
        this.primaryPhone = primaryPhone;
    }

    public String getSecondaryPhone() {
        return secondaryPhone;
    }

    public void setSecondaryPhone(String secondaryPhone) {
        this.secondaryPhone = secondaryPhone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public String getUniversityEducation() {
        return universityEducation;
    }

    public void setUniversityEducation(String universityEducation) {
        this.universityEducation = universityEducation;
    }
}