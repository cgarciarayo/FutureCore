package com.empresa.backend.services.impl;

import com.empresa.backend.dtos.analysis.DashboardAnalysisResponseDto;
import com.empresa.backend.entities.Employee;
import com.empresa.backend.entities.EmployeeProject;
import com.empresa.backend.entities.Project;
import com.empresa.backend.repositories.EmployeeProjectRepository;
import com.empresa.backend.repositories.EmployeeRepository;
import com.empresa.backend.repositories.ProjectRepository;
import com.empresa.backend.services.AnalysisService;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Implementa la logica de analisis del dashboard mediante Python.
 */
@Service
@Transactional(readOnly = true)
public class AnalysisServiceImpl implements AnalysisService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AnalysisServiceImpl.class);

    private final EmployeeRepository employeeRepository;
    private final ProjectRepository projectRepository;
    private final EmployeeProjectRepository employeeProjectRepository;
    private final ObjectMapper objectMapper;

    @Value("${analysis.python.command}")
    private String pythonCommand;

    @Value("${analysis.python.script.path}")
    private String pythonScriptPath;

    /**
     * Constructor con dependencias.
     *
     * @param employeeRepository repositorio de empleados
     * @param projectRepository repositorio de proyectos
     * @param employeeProjectRepository repositorio de asignaciones
     * @param objectMapper mapper para conversiones JSON
     */
    public AnalysisServiceImpl(
            EmployeeRepository employeeRepository,
            ProjectRepository projectRepository,
            EmployeeProjectRepository employeeProjectRepository,
            ObjectMapper objectMapper) {
        this.employeeRepository = employeeRepository;
        this.projectRepository = projectRepository;
        this.employeeProjectRepository = employeeProjectRepository;
        this.objectMapper = objectMapper;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public DashboardAnalysisResponseDto getDashboardAnalysis() {
        LOGGER.info("Voy a obtener el analisis del dashboard");

        List<Employee> employees = employeeRepository.findAll();
        List<Project> projects = projectRepository.findAll();
        List<EmployeeProject> employeeProjects = employeeProjectRepository.findAll();

        try {
            DashboardAnalysisResponseDto response = executePythonAnalysis(
                    employees,
                    projects,
                    employeeProjects
            );

            LOGGER.info("He construido correctamente el analisis del dashboard con Python");
            return response;
        } catch (Exception e) {
            LOGGER.error("Ha fallado la ejecucion del analisis con Python", e);
            throw new RuntimeException("No se ha podido generar el analisis del dashboard.", e);
        }
    }

    /**
     * Ejecuta el script de Python encargado del analisis del dashboard.
     *
     * @param employees lista de empleados
     * @param projects lista de proyectos
     * @param employeeProjects lista de asignaciones
     * @return respuesta completa del dashboard
     * @throws IOException error de entrada/salida
     * @throws InterruptedException error de interrupcion del proceso
     */
    private DashboardAnalysisResponseDto executePythonAnalysis(
            List<Employee> employees,
            List<Project> projects,
            List<EmployeeProject> employeeProjects) throws IOException, InterruptedException {

        Map<String, Object> inputData = new LinkedHashMap<>();
        inputData.put("employees", employees);
        inputData.put("projects", projects);
        inputData.put("employeeProjects", employeeProjects);

        File tempInputFile = Files.createTempFile("futurecore-dashboard-input", ".json").toFile();
        objectMapper.writeValue(tempInputFile, inputData);

        File pythonScriptFile = new File(pythonScriptPath);

        ProcessBuilder processBuilder = new ProcessBuilder(
                pythonCommand,
                pythonScriptFile.getAbsolutePath(),
                tempInputFile.getAbsolutePath()
        );

        processBuilder.directory(new File(System.getProperty("user.dir")));
        processBuilder.redirectErrorStream(true);

        Process process = processBuilder.start();

        String output = new String(process.getInputStream().readAllBytes());
        int exitCode = process.waitFor();

        boolean deleted = tempInputFile.delete();
        if (!deleted) {
            LOGGER.warn("No he podido eliminar el fichero temporal de entrada: {}", tempInputFile.getAbsolutePath());
        }

        if (exitCode != 0) {
            throw new RuntimeException("El script de Python ha finalizado con error: " + output);
        }

        if (output == null || output.isBlank()) {
            throw new RuntimeException("El script de Python no ha devuelto contenido.");
        }

        return objectMapper.readValue(output, DashboardAnalysisResponseDto.class);
    }
}