DROP DATABASE IF EXISTS practica;
CREATE DATABASE practica
CHARACTER SET utf8mb4
COLLATE utf8mb4_spanish_ci;

USE practica;

CREATE TABLE em_empleados (
    id_empleado INT UNSIGNED NOT NULL AUTO_INCREMENT,
    tx_nif VARCHAR(9) NOT NULL,
    tx_nombre VARCHAR(30) NOT NULL,
    tx_apellido1 VARCHAR(40) NOT NULL,
    tx_apellido2 VARCHAR(40) NOT NULL,
    f_nacimiento DATE NOT NULL,
    n_telefono1 VARCHAR(12) NOT NULL,
    n_telefono2 VARCHAR(12) NOT NULL,
    tx_email VARCHAR(100) NOT NULL,
    f_alta DATE NOT NULL,
    f_baja DATE NULL,
    cx_edocivil CHAR(1) NOT NULL,
    b_formacionu CHAR(1) NOT NULL,

    CONSTRAINT pk_em_empleados PRIMARY KEY (id_empleado),
    CONSTRAINT uk_em_empleados_tx_nif UNIQUE (tx_nif),
    CONSTRAINT uk_em_empleados_tx_email UNIQUE (tx_email),
    CONSTRAINT ck_em_empleados_cx_edocivil CHECK (cx_edocivil IN ('S', 'C')),
    CONSTRAINT ck_em_empleados_b_formacionu CHECK (b_formacionu IN ('S', 'N')),
    CONSTRAINT ck_em_empleados_f_baja CHECK (f_baja IS NULL OR f_baja >= f_alta)
) ENGINE = InnoDB;

CREATE TABLE pr_proyectos (
    id_proyecto INT UNSIGNED NOT NULL AUTO_INCREMENT,
    tx_descripcion VARCHAR(125) NOT NULL,
    f_inicio DATE NOT NULL,
    f_fin DATE NULL,
    f_baja DATE NULL,
    tx_lugar VARCHAR(60) NOT NULL,
    tx_observaciones VARCHAR(300) NOT NULL,

    CONSTRAINT pk_pr_proyectos PRIMARY KEY (id_proyecto),
    CONSTRAINT ck_pr_proyectos_f_fin CHECK (f_fin IS NULL OR f_fin >= f_inicio),
    CONSTRAINT ck_pr_proyectos_f_baja CHECK (f_baja IS NULL OR f_baja >= f_inicio)
) ENGINE = InnoDB;

CREATE TABLE pr_empleados_proyecto (
    id_proyecto INT UNSIGNED NOT NULL,
    id_empleado INT UNSIGNED NOT NULL,
    f_alta DATE NOT NULL,

    CONSTRAINT pk_pr_empleados_proyecto PRIMARY KEY (id_proyecto, id_empleado),

    CONSTRAINT fk_pr_empleados_proyecto_pr_proyectos
        FOREIGN KEY (id_proyecto)
        REFERENCES pr_proyectos (id_proyecto)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT fk_pr_empleados_proyecto_em_empleados
        FOREIGN KEY (id_empleado)
        REFERENCES em_empleados (id_empleado)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
) ENGINE = InnoDB;

CREATE INDEX idx_em_empleados_f_baja ON em_empleados (f_baja);
CREATE INDEX idx_em_empleados_tx_nombre_apellidos
    ON em_empleados (tx_nombre, tx_apellido1, tx_apellido2);

CREATE INDEX idx_pr_proyectos_f_baja ON pr_proyectos (f_baja);
CREATE INDEX idx_pr_proyectos_tx_descripcion ON pr_proyectos (tx_descripcion);

CREATE INDEX idx_pr_empleados_proyecto_id_empleado
    ON pr_empleados_proyecto (id_empleado);