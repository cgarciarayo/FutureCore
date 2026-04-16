package com.empresa.backend.mappers;

import com.empresa.backend.dtos.request.EmployeeRequestDto;
import com.empresa.backend.dtos.response.EmployeePageResponseDto;
import com.empresa.backend.dtos.response.EmployeeResponseDto;
import com.empresa.backend.entities.Employee;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

/**
 * Realiza la conversion entre la entidad Employee y sus DTOs.
 */
@Component
public class EmployeeMapper {

    /**
     * Convierte una entidad Employee en un DTO de respuesta.
     *
     * @param employee entidad de empleado
     * @return DTO de respuesta de empleado
     */
    public EmployeeResponseDto toResponseDto(Employee employee) {
        EmployeeResponseDto employeeResponseDto = new EmployeeResponseDto();
        employeeResponseDto.setId(employee.getId());
        employeeResponseDto.setNif(employee.getNif());
        employeeResponseDto.setName(employee.getName());
        employeeResponseDto.setFirstSurname(employee.getFirstSurname());
        employeeResponseDto.setSecondSurname(employee.getSecondSurname());
        employeeResponseDto.setBirthDate(employee.getBirthDate());
        employeeResponseDto.setPrimaryPhone(employee.getPrimaryPhone());
        employeeResponseDto.setSecondaryPhone(employee.getSecondaryPhone());
        employeeResponseDto.setEmail(employee.getEmail());
        employeeResponseDto.setRegistrationDate(employee.getRegistrationDate());
        employeeResponseDto.setDeregistrationDate(employee.getDeregistrationDate());
        employeeResponseDto.setMaritalStatus(employee.getMaritalStatus());
        employeeResponseDto.setUniversityEducation(employee.getUniversityEducation());

        return employeeResponseDto;
    }

    /**
     * Convierte un DTO de peticion en una entidad Employee.
     *
     * @param employeeRequestDto DTO de peticion de empleado
     * @return entidad Employee
     */
    public Employee toEntity(EmployeeRequestDto employeeRequestDto) {
        Employee employee = new Employee();
        employee.setNif(employeeRequestDto.getNif());
        employee.setName(employeeRequestDto.getName());
        employee.setFirstSurname(employeeRequestDto.getFirstSurname());
        employee.setSecondSurname(employeeRequestDto.getSecondSurname());
        employee.setBirthDate(employeeRequestDto.getBirthDate());
        employee.setPrimaryPhone(employeeRequestDto.getPrimaryPhone());
        employee.setSecondaryPhone(employeeRequestDto.getSecondaryPhone());
        employee.setEmail(employeeRequestDto.getEmail());
        employee.setRegistrationDate(employeeRequestDto.getRegistrationDate());
        employee.setMaritalStatus(employeeRequestDto.getMaritalStatus());
        employee.setUniversityEducation(employeeRequestDto.getUniversityEducation());

        return employee;
    }

    /**
     * Convierte una lista de entidades Employee en una lista de DTOs de respuesta.
     *
     * @param employees lista de entidades Employee
     * @return lista de DTOs de respuesta
     */
    public List<EmployeeResponseDto> toResponseDtoList(List<Employee> employees) {
        return employees.stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    /**
     * Convierte una pagina de empleados en una respuesta paginada.
     *
     * @param employeePage pagina de empleados
     * @return respuesta paginada
     */
    public EmployeePageResponseDto toPageResponseDto(Page<Employee> employeePage) {
        EmployeePageResponseDto response = new EmployeePageResponseDto();
        response.setContent(toResponseDtoList(employeePage.getContent()));
        response.setPage(employeePage.getNumber());
        response.setSize(employeePage.getSize());
        response.setTotalElements(employeePage.getTotalElements());
        response.setTotalPages(employeePage.getTotalPages());
        response.setFirst(employeePage.isFirst());
        response.setLast(employeePage.isLast());

        return response;
    }
}