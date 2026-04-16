package com.empresa.backend.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

/**
 * Representa la entidad de empleado de la aplicacion.
 */
@Entity
@Table(name = "em_empleados")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empleado")
    private Integer id;

    @Column(name = "tx_nif", nullable = false, unique = true, length = 9)
    private String nif;

    @Column(name = "tx_nombre", nullable = false, length = 30)
    private String name;

    @Column(name = "tx_apellido1", nullable = false, length = 40)
    private String firstSurname;

    @Column(name = "tx_apellido2", nullable = false, length = 40)
    private String secondSurname;

    @Column(name = "f_nacimiento", nullable = false)
    private LocalDate birthDate;

    @Column(name = "n_telefono1", nullable = false, length = 12)
    private String primaryPhone;

    @Column(name = "n_telefono2", nullable = false, length = 12)
    private String secondaryPhone;

    @Column(name = "tx_email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "f_alta", nullable = false)
    private LocalDate registrationDate;

    @Column(name = "f_baja")
    private LocalDate deregistrationDate;

    @Column(name = "cx_edocivil", nullable = false, length = 1)
    private String maritalStatus;

    @Column(name = "b_formacionu", nullable = false, length = 1)
    private String universityEducation;

    /**
     * Constructor vacio requerido por JPA.
     */
    public Employee() {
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
     * Obtiene el correo electronico del empleado.
     *
     * @return correo electronico del empleado
     */
    public String getEmail() {
        return email;
    }

    /**
     * Establece el correo electronico del empleado.
     *
     * @param email correo electronico del empleado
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