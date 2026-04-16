# FutureCore

FutureCore es una aplicación web full stack orientada a la gestión interna de empleados, proyectos y asignaciones, desarrollada como proyecto práctico con una arquitectura separada en backend y frontend.

El proyecto ha sido construido con una línea visual corporativa y con una estructura organizada, aplicando buenas prácticas de desarrollo, separación por capas, validaciones y uso de contenedores Docker para facilitar su ejecución.

---

## Tecnologías utilizadas

### Backend
- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Python 3

### Frontend
- Vue 3
- Vite
- Vue Router
- Axios
- CSS

### Entorno y despliegue
- Docker
- Docker Compose

---

## Funcionalidades principales

- Gestión de empleados  
  - Alta de empleados  
  - Edición de empleados  
  - Eliminación de empleados  
  - Listado paginado  

- Gestión de proyectos  
  - Alta de proyectos  
  - Edición de proyectos  
  - Eliminación de proyectos  
  - Listado paginado  

- Gestión de asignaciones  
  - Relación entre empleados y proyectos  
  - Alta de asignaciones  
  - Consulta de asignaciones  
  - Eliminación de asignaciones  

- Dashboard  
  - Visualización de datos generales del sistema  
  - Integración de análisis con Python  

---

## Estructura del proyecto

```text
FutureCore/
├── backend/
├── frontend/
├── docker-compose.yml
└── README.md

