CREATE DATABASE  MusicaFactory;
USE MusicaFactory;

CREATE TABLE Usuario (
    id INT IDENTITY(1,1) PRIMARY KEY,
    nombre_usuario NVARCHAR(50) UNIQUE NOT NULL,
    password NVARCHAR(100) NOT NULL
);
GO

CREATE TABLE Reproductor (
    id INT IDENTITY(1,1) PRIMARY KEY,
    tipo NVARCHAR(20) NOT NULL,
    ruta_archivo NVARCHAR(255) NOT NULL,
    fecha_creacion DATE NOT NULL,
    usuario_id INT FOREIGN KEY REFERENCES Usuario(id)
);
GO
select*from Usuario
select*from Reproductor