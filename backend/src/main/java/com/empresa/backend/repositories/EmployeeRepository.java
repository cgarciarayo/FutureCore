package com.empresa.backend.repositories;

import com.empresa.backend.entities.Employee;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de acceso a datos para la entidad Employee.
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    /**
     * Obtiene los empleados activos paginados.
     *
     * @param pageable configuracion de paginacion
     * @return pagina de empleados activos
     */
    Page<Employee> findByDeregistrationDateIsNull(Pageable pageable);

    /**
     * Obtiene todos los empleados activos ordenados por identificador ascendente.
     *
     * @return lista de empleados activos
     */
    List<Employee> findByDeregistrationDateIsNullOrderByIdAsc();

    /**
     * Busca un empleado activo por su identificador.
     *
     * @param id identificador del empleado
     * @return empleado activo encontrado
     */
    Optional<Employee> findByIdAndDeregistrationDateIsNull(Integer id);

    /**
     * Comprueba si existe un empleado con el nif indicado.
     *
     * @param nif nif del empleado
     * @return true si existe un empleado con ese nif
     */
    boolean existsByNif(String nif);

    /**
     * Comprueba si existe un empleado con el email indicado.
     *
     * @param email email del empleado
     * @return true si existe un empleado con ese email
     */
    boolean existsByEmail(String email);

    /**
     * Comprueba si existe otro empleado con el nif indicado.
     *
     * @param nif nif del empleado
     * @param id identificador a excluir
     * @return true si existe otro empleado con ese nif
     */
    boolean existsByNifAndIdNot(String nif, Integer id);

    /**
     * Comprueba si existe otro empleado con el email indicado.
     *
     * @param email email del empleado
     * @param id identificador a excluir
     * @return true si existe otro empleado con ese email
     */
    boolean existsByEmailAndIdNot(String email, Integer id);
}