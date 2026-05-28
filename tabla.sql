-- 1. Crear la base de datos
CREATE DATABASE Pasteleria;

-- Usar la base de datos recién creada
USE Pasteleria;

-- 2. Crear la tabla TortaChocolate
CREATE TABLE TortaChocolate (
    ID INT AUTO_INCREMENT PRIMARY KEY, -- En MySQL se usa AUTO_INCREMENT para el ID
    Nombre VARCHAR(100) NOT NULL,      -- Nombre o variedad de la torta
    Tamano VARCHAR(50) NOT NULL,       -- Pequeña, Mediana, Grande, 12 porciones, etc.
    Precio DECIMAL(10, 2) NOT NULL,    -- Precio con dos decimales
    Stock INT NOT NULL                 -- Cantidad disponible en tienda
);

-- 3. Insertar 5 datos de muestra
INSERT INTO TortaChocolate (Nombre, Tamano, Precio, Stock)
VALUES 
('Torta de Chocolate Clásica', 'Mediana', 25.50, 8),
('Torta Fudge con Nueces', 'Grande', 38.00, 4),
('Marquise de Chocolate (Sin Gluten)', 'Pequeña', 18.90, 5),
('Torta Selva Negra Tradicional', 'Grande', 42.00, 3),
('Mini Torta de Chocolate y Manjar', 'Porción Individual', 6.50, 15);

-- 4. Verificar que los datos se guardaron correctamente
SELECT * FROM TortaChocolate;