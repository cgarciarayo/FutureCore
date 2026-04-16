USE practica;

-- ============================================
-- DATOS DE PRUEBA PARA FUTURECORE
-- ============================================

-- ============================================
-- EMPLEADOS
-- ============================================

INSERT INTO em_empleados (
    id_empleado,
    tx_nif,
    tx_nombre,
    tx_apellido1,
    tx_apellido2,
    f_nacimiento,
    n_telefono1,
    n_telefono2,
    tx_email,
    f_alta,
    f_baja,
    cx_edocivil,
    b_formacionu
) VALUES
(101, '48273156M', 'Claudia', 'Romero', 'Prieto', '1983-04-12', '611274893', '672184305', 'claudia.romero@futurecore.es', '2011-02-14', NULL, 'C', 'S'),
(102, '59318427H', 'Alvaro', 'Navarro', 'Santos', '1979-09-03', '622408157', '689143276', 'alvaro.navarro@futurecore.es', '2012-06-04', NULL, 'C', 'S'),
(103, '71492038J', 'Marta', 'Campos', 'Lorenzo', '1988-01-21', '637291804', '655380217', 'marta.campos@futurecore.es', '2014-09-15', NULL, 'S', 'S'),
(104, '38165092T', 'Javier', 'Ortega', 'Molina', '1991-07-18', '646203918', '618407532', 'javier.ortega@futurecore.es', '2016-03-01', NULL, 'C', 'N'),
(105, '26741839R', 'Nuria', 'Delgado', 'Vega', '1986-11-09', '653109842', '679230154', 'nuria.delgado@futurecore.es', '2017-05-22', NULL, 'S', 'S'),
(106, '50834196L', 'Sergio', 'Pena', 'Iglesias', '1994-02-27', '619874205', '661935028', 'sergio.pena@futurecore.es', '2018-10-08', NULL, 'S', 'N'),
(107, '62417953B', 'Paula', 'Herrera', 'Saez', '1990-05-14', '632145970', '676408251', 'paula.herrera@futurecore.es', '2019-01-21', NULL, 'C', 'S'),
(108, '45973218K', 'Daniel', 'Rivas', 'Merino', '1985-08-30', '641507329', '684972130', 'daniel.rivas@futurecore.es', '2015-11-02', '2023-04-28', 'C', 'S'),
(109, '33690471Q', 'Elena', 'Crespo', 'Fuentes', '1996-12-06', '654398712', '617250984', 'elena.crespo@futurecore.es', '2020-07-13', NULL, 'S', 'S'),
(110, '78214569P', 'Victor', 'Santana', 'Rey', '1993-03-10', '665721843', '629804311', 'victor.santana@futurecore.es', '2021-02-01', NULL, 'S', 'N'),
(111, '41820763N', 'Lucia', 'Paredes', 'Gil', '1998-06-25', '678132904', '636517429', 'lucia.paredes@futurecore.es', '2022-09-19', NULL, 'S', 'S'),
(112, '52964318C', 'Raul', 'Benitez', 'Cano', '1989-10-01', '687403215', '621948370', 'raul.benitez@futurecore.es', '2013-04-11', NULL, 'C', 'N'),
(113, '69025147V', 'Irene', 'Mendez', 'Soler', '1995-01-17', '612490783', '668130294', 'irene.mendez@futurecore.es', '2023-01-09', NULL, 'S', 'S'),
(114, '24761835X', 'Adrian', 'Lozano', 'Pascual', '1997-09-28', '623715409', '657240913', 'adrian.lozano@futurecore.es', '2024-03-04', NULL, 'S', 'N'),
(115, '57182436D', 'Beatriz', 'Montero', 'Carrasco', '1987-02-11', '634082571', '674150382', 'beatriz.montero@futurecore.es', '2016-09-12', NULL, 'C', 'S'),
(116, '80531924F', 'Tomas', 'Requena', 'Pastor', '1982-04-07', '645713298', '683204715', 'tomas.requena@futurecore.es', '2010-01-18', '2021-12-31', 'C', 'N'),
(117, '46821357Y', 'Sara', 'Leon', 'Rubio', '1992-11-22', '656280149', '619340782', 'sara.leon@futurecore.es', '2018-06-25', NULL, 'S', 'S'),
(118, '73159046G', 'Hugo', 'Pastor', 'Acosta', '1999-05-05', '667021538', '628174390', 'hugo.pastor@futurecore.es', '2025-02-10', NULL, 'S', 'N'),
(119, '35498271W', 'Noelia', 'Soria', 'Nieto', '1994-07-19', '611539728', '672480315', 'noelia.soria@futurecore.es', '2021-11-15', NULL, 'C', 'S'),
(120, '64310728A', 'Marcos', 'Valero', 'Espinosa', '1991-01-30', '622871594', '681320476', 'marcos.valero@futurecore.es', '2017-02-06', NULL, 'S', 'N');

-- ============================================
-- PROYECTOS
-- ============================================

INSERT INTO pr_proyectos (
    id_proyecto,
    tx_descripcion,
    f_inicio,
    f_fin,
    f_baja,
    tx_lugar,
    tx_observaciones
) VALUES
(201, 'Migracion del portal corporativo a arquitectura modular', '2022-01-17', '2022-11-30', NULL, 'Madrid', 'Proyecto de modernizacion del portal interno con rediseño de navegacion y mejora de rendimiento.'),
(202, 'Implantacion del cuadro de mando comercial', '2023-02-06', '2023-09-22', NULL, 'Barcelona', 'Desarrollo del panel de seguimiento para ventas, margenes y conversion por zonas.'),
(203, 'Automatizacion de informes financieros mensuales', '2021-09-13', '2022-03-18', NULL, 'Valencia', 'Integracion de fuentes internas para reducir trabajo manual del cierre mensual.'),
(204, 'Renovacion de la intranet de recursos humanos', '2024-01-15', NULL, NULL, 'Madrid', 'Nueva intranet con autoservicio del empleado, documentacion y flujos de solicitud.'),
(205, 'Sistema de seguimiento de incidencias operativas', '2023-05-08', NULL, NULL, 'Sevilla', 'Aplicacion para registrar, priorizar y resolver incidencias de operacion interna.'),
(206, 'Integracion de proveedores logisticos en tiempo real', '2022-07-04', '2024-02-28', NULL, 'Bilbao', 'Conectores para trazabilidad de envios y sincronizacion de estados con terceros.'),
(207, 'Plataforma de evaluacion de desempeño interno', '2024-09-02', NULL, NULL, 'Malaga', 'Herramienta para evaluaciones periodicas, feedback y seguimiento de objetivos.'),
(208, 'Optimizacion del proceso de alta de clientes', '2021-03-01', '2021-10-20', NULL, 'Madrid', 'Revision integral del proceso de onboarding para acortar tiempos de activacion.'),
(209, 'Repositorio documental unificado para areas corporativas', '2025-01-13', NULL, NULL, 'Valencia', 'Centralizacion del acceso a documentacion con permisos por area y versionado.'),
(210, 'Piloto de analitica predictiva para rotacion de plantilla', '2025-06-02', NULL, NULL, 'Barcelona', 'Proyecto exploratorio de analitica avanzada sobre permanencia, bajas y evolucion de equipos.'),
(211, 'Rediseño del sistema de asignacion de recursos', '2023-10-16', NULL, NULL, 'Madrid', 'Mejora del reparto de personas por proyecto segun disponibilidad y carga historica.'),
(212, 'Oficina digital para coordinacion de sedes', '2024-04-22', NULL, NULL, 'Sevilla', 'Espacio digital compartido para coordinacion operativa entre sedes y responsables locales.');

-- ============================================
-- ASIGNACIONES EMPLEADO-PROYECTO
-- ============================================

INSERT INTO pr_empleados_proyecto (
    id_proyecto,
    id_empleado,
    f_alta
) VALUES
(201, 101, '2022-01-17'),
(201, 102, '2022-01-17'),
(201, 112, '2022-01-24'),
(201, 115, '2022-02-01'),

(202, 103, '2023-02-06'),
(202, 105, '2023-02-13'),
(202, 107, '2023-02-20'),
(202, 119, '2023-03-01'),

(203, 102, '2021-09-13'),
(203, 108, '2021-09-20'),
(203, 116, '2021-09-27'),

(204, 101, '2024-01-15'),
(204, 104, '2024-01-22'),
(204, 111, '2024-02-05'),
(204, 113, '2024-02-12'),
(204, 115, '2024-02-19'),

(205, 106, '2023-05-08'),
(205, 107, '2023-05-15'),
(205, 117, '2023-06-01'),
(205, 120, '2023-06-12'),

(206, 102, '2022-07-04'),
(206, 105, '2022-07-11'),
(206, 112, '2022-07-18'),
(206, 115, '2022-07-25'),

(207, 103, '2024-09-02'),
(207, 109, '2024-09-09'),
(207, 113, '2024-09-16'),
(207, 118, '2025-02-17'),

(208, 101, '2021-03-01'),
(208, 116, '2021-03-08'),

(209, 104, '2025-01-13'),
(209, 114, '2025-03-10'),

(211, 107, '2023-10-16'),
(211, 109, '2023-10-23'),
(211, 110, '2023-10-30'),
(211, 119, '2023-11-06'),
(211, 120, '2023-11-13');