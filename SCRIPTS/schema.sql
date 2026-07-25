-- ============================================================
-- Script de creación de base de datos - Sistema de Inventario
-- Grupo Castores - Evaluación Técnica
-- DBMS: MySQL 8.0
-- ============================================================

CREATE DATABASE IF NOT EXISTS castores_inventario
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE castores_inventario;

-- ---------------------------------------------------------
-- Tabla roles
-- ---------------------------------------------------------
CREATE TABLE roles (
  idRol   INT(2)      NOT NULL AUTO_INCREMENT,
  nombre  VARCHAR(30) NOT NULL,
  PRIMARY KEY (idRol),
  UNIQUE KEY uk_roles_nombre (nombre)
);

-- ---------------------------------------------------------
-- Tabla usuarios
-- ---------------------------------------------------------
CREATE TABLE usuarios (
  idUsuario   INT(6)       NOT NULL AUTO_INCREMENT,
  nombre      VARCHAR(100) NOT NULL,
  correo      VARCHAR(50)  NOT NULL,
  contrasena  VARCHAR(255) NOT NULL,   -- se guarda con hash (BCrypt)
  idRol       INT(2)       NOT NULL,
  estatus     INT(1)       NOT NULL DEFAULT 1, -- 1 activo, 0 inactivo
  PRIMARY KEY (idUsuario),
  UNIQUE KEY uk_usuarios_correo (correo),
  CONSTRAINT fk_usuarios_rol FOREIGN KEY (idRol) REFERENCES roles(idRol)
);

-- ---------------------------------------------------------
-- Tabla productos
-- ---------------------------------------------------------
CREATE TABLE productos (
  idProducto  INT(6)       NOT NULL AUTO_INCREMENT,
  nombre      VARCHAR(100) NOT NULL,
  cantidad    INT(11)      NOT NULL DEFAULT 0,
  estatus     INT(1)       NOT NULL DEFAULT 1, -- 1 activo, 0 inactivo (dado de baja)
  PRIMARY KEY (idProducto)
);

-- ---------------------------------------------------------
-- Tabla movimientos (historial de entradas y salidas)
-- ---------------------------------------------------------
CREATE TABLE movimientos (
  idMovimiento    INT(11)     NOT NULL AUTO_INCREMENT,
  idProducto      INT(6)      NOT NULL,
  idUsuario       INT(6)      NOT NULL,
  tipoMovimiento  VARCHAR(10) NOT NULL,   -- 'ENTRADA' o 'SALIDA'
  cantidad        INT(11)     NOT NULL,
  fecha           DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (idMovimiento),
  CONSTRAINT fk_mov_producto FOREIGN KEY (idProducto) REFERENCES productos(idProducto),
  CONSTRAINT fk_mov_usuario  FOREIGN KEY (idUsuario)  REFERENCES usuarios(idUsuario),
  CONSTRAINT chk_tipo_movimiento CHECK (tipoMovimiento IN ('ENTRADA','SALIDA'))
);

-- ---------------------------------------------------------
-- Datos iniciales (seed)
-- ---------------------------------------------------------
INSERT INTO roles (nombre) VALUES ('ADMINISTRADOR'), ('ALMACENISTA');

-- Contraseñas en texto plano abajo son solo referencia;
-- la app las guarda ya encriptadas con BCrypt al momento del registro/seed real.
-- admin@castores.com / admin123   -> ADMINISTRADOR
-- almacen@castores.com / almacen123 -> ALMACENISTA
