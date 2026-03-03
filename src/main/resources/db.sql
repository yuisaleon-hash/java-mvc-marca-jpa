-
-- Crear base de datos (ejecutar solo si no existe)
CREATE DATABASE marca_db;

-- Conectarse a la base de datos
\c marca_db;

-- Crear tabla marca
CREATE TABLE marca (
                       id      SERIAL PRIMARY KEY,
                       nombre  VARCHAR(100) NOT NULL,
                       precio  DOUBLE PRECISION NOT NULL
);

-- ============================================
--   DATOS DE PRUEBA
-- ============================================

INSERT INTO marca (nombre, precio) VALUES ('Samsung', 1500.00);
INSERT INTO marca (nombre, precio) VALUES ('Apple', 2500.00);
INSERT INTO marca (nombre, precio) VALUES ('Sony', 1200.00);
INSERT INTO marca (nombre, precio) VALUES ('LG', 900.00);
INSERT INTO marca (nombre, precio) VALUES ('Huawei', 1100.00);
INSERT INTO marca (nombre, precio) VALUES ('Xiaomi', 800.00);
INSERT INTO marca (nombre, precio) VALUES ('Lenovo', 950.00);
INSERT INTO marca (nombre, precio) VALUES ('HP', 1050.00);

