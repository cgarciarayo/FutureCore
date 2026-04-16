package com.empresa.backend.controllers;

import com.empresa.backend.dtos.request.EmployeeRequestDto;
import com.empresa.backend.dtos.response.EmployeePageResponseDto;
import com.empresa.backend.dtos.response.EmployeeResponseDto;
import com.empresa.backend.entities.Employee;
import com.empresa.backend.mappers.EmployeeMapper;
import com.empresa.backend.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para la gestion de empleados.
 */
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final EmployeeMapper employeeMapper;

    /**
     * Constructor con dependencias.
     *
     * @param employeeService servicio de empleados
     * @param employeeMapper mapper de empleados
     */
    public EmployeeController(EmployeeService employeeService, EmployeeMapper employeeMapper) {
        this.employeeService = employeeService;
        this.employeeMapper = employeeMapper;
    }

    /**
     * Obtiene los empleados activos paginados.
     *
     * @param page numero de pagina
     * @param size tamano de pagina
     * @return pagina de empleados activos
     */
    @GetMapping
    public ResponseEntity<EmployeePageResponseDto> getActiveEmployeesPage(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "5") Integer size) {

        Page<Employee> employeePage = employeeService.getActiveEmployeesPage(page, size);
        EmployeePageResponseDto response = employeeMapper.toPageResponseDto(employeePage);

        return ResponseEntity.ok(response);
    }

    /**
     * Obtiene un empleado activo por su identificador.
     *
     * @param id identificador del empleado
     * @return empleado encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> getActiveEmployeeById(@PathVariable Integer id) {
        Employee employee = employeeService.getActiveEmployeeById(id);
        EmployeeResponseDto response = employeeMapper.toResponseDto(employee);

        return ResponseEntity.ok(response);
    }

    /**
     * Guarda un nuevo empleado.
     *
     * @param employeeRequestDto datos del empleado
     * @return empleado guardado
     */
    @PostMapping
    public ResponseEntity<EmployeeResponseDto> saveEmployee(@Valid @RequestBody EmployeeRequestDto employeeRequestDto) {
        Employee employee = employeeMapper.toEntity(employeeRequestDto);
        Employee savedEmployee = employeeService.saveEmployee(employee);
        EmployeeResponseDto response = employeeMapper.toResponseDto(savedEmployee);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Actualiza un empleado existente.
     *
     * @param id identificador del empleado
     * @param employeeRequestDto datos actualizados del empleado
     * @return empleado actualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> updateEmployee(@PathVariable Integer id,
                                                              @Valid @RequestBody EmployeeRequestDto employeeRequestDto) {
        Employee employee = employeeMapper.toEntity(employeeRequestDto);
        Employee updatedEmployee = employeeService.updateEmployee(id, employee);
        EmployeeResponseDto response = employeeMapper.toResponseDto(updatedEmployee);

        return ResponseEntity.ok(response);
    }

    /**
     * Da de baja logica a un empleado.
     *
     * @param id identificador del empleado
     * @return respuesta sin contenido
     */
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateEmployee(@PathVariable Integer id) {
        employeeService.deactivateEmployee(id);
        return ResponseEntity.noContent().build();
    }
}