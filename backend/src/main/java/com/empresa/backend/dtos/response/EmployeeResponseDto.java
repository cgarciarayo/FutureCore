package com.empresa.backend.dtos.response;

import java.time.LocalDate;

/**
 * Representa la respuesta de empleado que devuelve la API.
 */
public class EmployeeResponseDto {

    private Integer id;
    private String nif;
    private String name;
    private String firstSurname;
    private String secondSurname;
    private LocalDate birthDate;
    private String primaryPhone;
    private String secondaryPhone;
    private String email;
    private LocalDate registrationDate;
    private LocalDate deregistrationDate;
    private String maritalStatus;
    private String universityEducation;

    /**
     * Constructor vacio.
     */
    public EmployeeResponseDto() {
    }

    /**
     * Obtiene el identificador del empleado.
     *
     * @return identificador del empleado
     */
    public Integer getId() {
        return id;
    }

    /**
     * Establece el identificador del empleado.
     *
     * @param id identificador del empleado
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Obtiene el nif del empleado.
     *
     * @return nif del empleado
     */
    public String getNif() {
        return nif;
    }

    /**
     * Establece el nif del empleado.
     *
     * @param nif nif del empleado
     */
    public void setNif(String nif) {
        this.nif = nif;
    }

    /**
     * Obtiene el nombre del empleado.
     *
     * @return nombre del empleado
     */
    public String getName() {
        return name;
    }

    /**
     * Establece el nombre del empleado.
     *
     * @param name nombre del empleado
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Obtiene el primer apellido del empleado.
     *
     * @return primer apellido del empleado
     */
    public String getFirstSurname() {
        return firstSurname;
    }

    /**
     * Establece el primer apellido del empleado.
     *
     * @param firstSurname primer apellido del empleado
     */
    public void setFirstSurname(String firstSurname) {
        this.firstSurname = firstSurname;
    }

    /**
     * Obtiene el segundo apellido del empleado.
     *
     * @return segundo apellido del empleado
     */
    public String getSecondSurname() {
        return secondSurname;
    }

    /**
     * Establece el segundo apellido del empleado.
     *
     * @param secondSurname segundo apellido del empleado
     */
    public void setSecondSurname(String secondSurname) {
        this.secondSurname = secondSurname;
    }

    /**
     * Obtiene la fecha de nacimiento del empleado.
     *
     * @return fecha de nacimiento del empleado
     */
    public LocalDate getBirthDate() {
        return birthDate;
    }

    /**
     * Establece la fecha de nacimiento del empleado.
     *
     * @param birthDate fecha de nacimiento del empleado
     */
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    /**
     * Obtiene el telefono principal del empleado.
     *
     * @return telefono principal del empleado
     */
    public String getPrimaryPhone() {
        return primaryPhone;
    }

    /**
     * Establece el telefono principal del empleado.
     *
     * @param primaryPhone telefono principal del empleado
     */
    public void setPrimaryPhone(String primaryPhone) {
        this.primaryPhone = primaryPhone;
    }

    /**
     * Obtiene el telefono secundario del empleado.
     *
     * @return telefono secundario del empleado
     */
    public String getSecondaryPhone() {
        return secondaryPhone;
    }

    /**
     * Establece el telefono secundario del empleado.
     *
     * @param secondaryPhone telefono secundario del empleado
     */
    public void setSecondaryPhone(String secondaryPhone) {
        this.secondaryPhone = secondaryPhone;
    }

    /**
     * Obtiene el email del empleado.
     *
     * @return email del empleado
     */
    public String getEmail() {
        return email;
    }

    /**
     * Establece el email del empleado.
     *
     * @param email email del empleado
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Obtiene la fecha de alta del empleado.
     *
     * @return fecha de alta del empleado
     */
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    /**
     * Establece la fecha de alta del empleado.
     *
     * @param registrationDate fecha de alta del empleado
     */
    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    /**
     * Obtiene la fecha de baja del empleado.
     *
     * @return fecha de baja del empleado
     */
    public LocalDate getDeregistrationDate() {
        return deregistrationDate;
    }

    /**
     * Establece la fecha de baja del empleado.
     *
     * @param deregistrationDate fecha de baja del empleado
     */
    public void setDeregistrationDate(LocalDate deregistrationDate) {
        this.deregistrationDate = deregistrationDate;
    }

    /**
     * Obtiene el estado civil del empleado.
     *
     * @return estado civil del empleado
     */
    public String getMaritalStatus() {
        return maritalStatus;
    }

    /**
     * Establece el estado civil del empleado.
     *
     * @param maritalStatus estado civil del empleado
     */
    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    /**
     * Obtiene el indicador de formacion universitaria.
     *
     * @return indicador de formacion universitaria
     */
    public String getUniversityEducation() {
        return universityEducation;
    }

    /**
     * Establece el indicador de formacion universitaria.
     *
     * @param universityEducation indicador de formacion universitaria
     */
    public void setUniversityEducation(String universityEducation) {
        this.universityEducation = universityEducation;
    }
}