package com.empresa.backend.services.impl;

import com.empresa.backend.entities.Employee;
import com.empresa.backend.entities.EmployeeProject;
import com.empresa.backend.entities.Project;
import com.empresa.backend.exceptions.BusinessException;
import com.empresa.backend.exceptions.ResourceNotFoundException;
import com.empresa.backend.repositories.EmployeeProjectRepository;
import com.empresa.backend.repositories.EmployeeRepository;
import com.empresa.backend.repositories.ProjectRepository;
import com.empresa.backend.services.EmployeeService;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementa la logica de negocio de empleados.
 */
@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    private final EmployeeRepository employeeRepository;
    private final EmployeeProjectRepository employeeProjectRepository;
    private final ProjectRepository projectRepository;

    /**
     * Constructor con dependencias.
     *
     * @param employeeRepository repositorio de empleados
     * @param employeeProjectRepository repositorio de asignaciones
     * @param projectRepository repositorio de proyectos
     */
    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               EmployeeProjectRepository employeeProjectRepository,
                               ProjectRepository projectRepository) {
        this.employeeRepository = employeeRepository;
        this.employeeProjectRepository = employeeProjectRepository;
        this.projectRepository = projectRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public Page<Employee> getActiveEmployeesPage(Integer page, Integer size) {
        LOGGER.info("Voy a obtener la pagina {} de empleados activos con tamaño {}", page, size);
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "id"));
        return employeeRepository.findByDeregistrationDateIsNull(pageRequest);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<Employee> getAllActiveEmployees() {
        LOGGER.info("Voy a obtener todos los empleados activos");
        return employeeRepository.findByDeregistrationDateIsNullOrderByIdAsc();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public Employee getActiveEmployeeById(Integer id) {
        LOGGER.info("Voy a obtener el empleado activo con id {}", id);
        return employeeRepository.findByIdAndDeregistrationDateIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No existe un empleado activo con el id indicado"
                ));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Employee saveEmployee(Employee employee) {
        LOGGER.info("Voy a guardar un nuevo empleado con nif {}", employee.getNif());

        if (employeeRepository.existsByNif(employee.getNif())) {
            LOGGER.warn("No puedo guardar el empleado porque el nif {} ya existe", employee.getNif());
            throw new BusinessException("Ya existe un empleado con el nif indicado");
        }

        if (employeeRepository.existsByEmail(employee.getEmail())) {
            LOGGER.warn("No puedo guardar el empleado porque el email {} ya existe", employee.getEmail());
            throw new BusinessException("Ya existe un empleado con el email indicado");
        }

        if (employee.getBirthDate().isAfter(LocalDate.now())) {
            LOGGER.warn("No puedo guardar el empleado porque la fecha de nacimiento es futura");
            throw new BusinessException("La fecha de nacimiento no puede ser posterior a la fecha actual");
        }

        if (employee.getRegistrationDate().isBefore(employee.getBirthDate())) {
            LOGGER.warn("No puedo guardar el empleado porque la fecha de alta es anterior a la fecha de nacimiento");
            throw new BusinessException("La fecha de alta no puede ser anterior a la fecha de nacimiento");
        }

        Employee savedEmployee = employeeRepository.save(employee);
        LOGGER.info("He guardado correctamente el empleado con id {}", savedEmployee.getId());

        return savedEmployee;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Employee updateEmployee(Integer id, Employee employee) {
        LOGGER.info("Voy a actualizar el empleado con id {}", id);

        Employee existingEmployee = getActiveEmployeeById(id);

        if (employeeRepository.existsByNifAndIdNot(employee.getNif(), id)) {
            LOGGER.warn("No puedo actualizar el empleado porque el nif {} ya pertenece a otro registro", employee.getNif());
            throw new BusinessException("Ya existe otro empleado con el nif indicado");
        }

        if (employeeRepository.existsByEmailAndIdNot(employee.getEmail(), id)) {
            LOGGER.warn("No puedo actualizar el empleado porque el email {} ya pertenece a otro registro", employee.getEmail());
            throw new BusinessException("Ya existe otro empleado con el email indicado");
        }

        if (employee.getBirthDate().isAfter(LocalDate.now())) {
            LOGGER.warn("No puedo actualizar el empleado porque la fecha de nacimiento es futura");
            throw new BusinessException("La fecha de nacimiento no puede ser posterior a la fecha actual");
        }

        if (employee.getRegistrationDate().isBefore(employee.getBirthDate())) {
            LOGGER.warn("No puedo actualizar el empleado porque la fecha de alta es anterior a la fecha de nacimiento");
            throw new BusinessException("La fecha de alta no puede ser anterior a la fecha de nacimiento");
        }

        existingEmployee.setNif(employee.getNif());
        existingEmployee.setName(employee.getName());
        existingEmployee.setFirstSurname(employee.getFirstSurname());
        existingEmployee.setSecondSurname(employee.getSecondSurname());
        existingEmployee.setBirthDate(employee.getBirthDate());
        existingEmployee.setPrimaryPhone(employee.getPrimaryPhone());
        existingEmployee.setSecondaryPhone(employee.getSecondaryPhone());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setRegistrationDate(employee.getRegistrationDate());
        existingEmployee.setMaritalStatus(employee.getMaritalStatus());
        existingEmployee.setUniversityEducation(employee.getUniversityEducation());

        Employee updatedEmployee = employeeRepository.save(existingEmployee);
        LOGGER.info("He actualizado correctamente el empleado con id {}", updatedEmployee.getId());

        return updatedEmployee;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deactivateEmployee(Integer id) {
        LOGGER.info("Voy a dar de baja al empleado con id {}", id);

        Employee employee = getActiveEmployeeById(id);

        if (employeeProjectRepository.existsByEmployeeId(id)) {
            List<EmployeeProject> employeeProjects = employeeProjectRepository.findByEmployeeId(id);

            List<Integer> projectIds = employeeProjects.stream()
                    .map(EmployeeProject::getProjectId)
                    .toList();

            List<Project> projects = projectRepository.findByIdIn(projectIds);

            String projectDescriptions = projects.stream()
                    .map(Project::getDescription)
                    .sorted()
                    .collect(Collectors.joining(", "));

            String fullName = String.join(" ",
                    employee.getName(),
                    employee.getFirstSurname(),
                    employee.getSecondSurname());

            LOGGER.warn("No puedo dar de baja al empleado con id {} porque tiene asignaciones activas", id);

            throw new BusinessException(
                    "No se puede dar de baja al empleado " + fullName
                            + " porque esta asignado a el/los proyecto/s "
                            + projectDescriptions
            );
        }

        employee.setDeregistrationDate(LocalDate.now());
        employeeRepository.save(employee);

        LOGGER.info("He dado de baja correctamente al empleado con id {}", id);
    }
}