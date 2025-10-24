-- system chcp 65001;

SET NAMES 'utf8mb4';
SET CHARACTER SET utf8mb4;

CREATE DATABASE taser
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE taser;

CREATE TABLE Usuario (
    id INT UNSIGNED NOT NULL AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    aPaterno VARCHAR(100) NOT NULL,
    aMaterno VARCHAR(100) NOT NULL,
    tipoDeUsuario VARCHAR(255) NOT NULL,
    estado BOOLEAN NOT NULL,
    PRIMARY KEY (id)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_unicode_ci;

CREATE TABLE Semestre (
    idSemestre INT AUTO_INCREMENT,
    descripcion VARCHAR(50) NOT NULL UNIQUE,
    PRIMARY KEY (idSemestre)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_unicode_ci;

CREATE TABLE Grupo (
    idGrupo INT AUTO_INCREMENT,
    nombreGrupo VARCHAR(50) NOT NULL,
    semestre_idSemestre INT NOT NULL,
    PRIMARY KEY (idGrupo),
    FOREIGN KEY (semestre_idSemestre) REFERENCES Semestre(idSemestre)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_unicode_ci;

CREATE TABLE Alumno (
    nControl INT UNSIGNED NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    aPaterno VARCHAR(100) NOT NULL,
    aMaterno VARCHAR(100) NOT NULL,
    CURP VARCHAR(18) UNIQUE NOT NULL,
    estado BOOLEAN NOT NULL DEFAULT,
    grupo_idGrupo INT NOT NULL,
    PRIMARY KEY (nControl),
    FOREIGN KEY (grupo_idGrupo) REFERENCES grupo(idGrupo)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_unicode_ci;

CREATE TABLE Reporte (
    idReporte INT AUTO_INCREMENT PRIMARY KEY,
    alumno VARCHAR(150) NOT NULL,
    grupo VARCHAR(50) NOT NULL,
    incidencia VARCHAR(255) NOT NULL,
    fecha DATE NOT NULL,
    alumno_nControl INT NOT NULL,
    FOREIGN KEY (alumno_nControl) REFERENCES Alumno(nControl)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_unicode_ci;

CREATE TABLE Citatorio (
    idCitatorio INT AUTO_INCREMENT PRIMARY KEY,
    alumno VARCHAR(150) NOT NULL,
    grupo VARCHAR(50) NOT NULL,
    fecha DATE NOT NULL,
    fCita DATE NOT NULL,
    hora TIME NOT NULL,
    cita TEXT NOT NULL,
    alumno_nControl INT NOT NULL,
    FOREIGN KEY (alumno_nControl) REFERENCES Alumno(nControl)
)
ENGINE=InnoDB
DEFAULT CHARSET=utf8mb4
COLLATE=utf8mb4_unicode_ci;