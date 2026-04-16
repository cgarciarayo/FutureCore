package com.empresa.backend.mappers;

import com.empresa.backend.dtos.response.EmployeeProjectResponseDto;
import com.empresa.backend.entities.EmployeeProject;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

/**
 * Realiza la conversion entre la entidad EmployeeProject y su DTO de respuesta.
 */
@Component
public class EmployeeProjectMapper {

    /**
     * Convierte una entidad EmployeeProject en un DTO de respuesta.
     *
     * @param employeeProject entidad de asignacion
     * @return DTO de respuesta
     */
    public EmployeeProjectResponseDto toResponseDto(EmployeeProject employeeProject) {
        EmployeeProjectResponseDto responseDto = new EmployeeProjectResponseDto();
        responseDto.setProjectId(employeeProject.getProjectId());
        responseDto.setEmployeeId(employeeProject.getEmployeeId());
        responseDto.setRegistrationDate(employeeProject.getRegistrationDate());

        return responseDto;
    }

    /**
     * Convierte una lista de entidades EmployeeProject en una lista de DTOs de respuesta.
     *
     * @param employeeProjects lista de asignaciones
     * @return lista de DTOs de respuesta
     */
    public List<EmployeeProjectResponseDto> toResponseDtoList(List<EmployeeProject> employeeProjects) {
        return employeeProjects.stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }
}