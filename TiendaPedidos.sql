-- Crear una nueva base de datos llamada TiendaPedidos
CREATE DATABASE TiendaPedidos;

-- Seleccionar la base de datos para trabajar en ella
USE TiendaPedidos;

-- =========================
-- TABLA CLIENTE
-- Guarda la información de los clientes
-- =========================
CREATE TABLE Cliente(

    -- Identificador único del cliente
    idCliente INT PRIMARY KEY,

    -- Nombre del cliente
    nombre VARCHAR(50),

    -- Teléfono del cliente
    telefono VARCHAR(15),

    -- Dirección del cliente
    direccion VARCHAR(100)
);

-- =========================
-- TABLA PRODUCTO
-- Guarda la información de los productos
-- =========================
CREATE TABLE Producto(

    -- Identificador único del producto
    idProducto INT PRIMARY KEY,

    -- Nombre del producto
    nombre VARCHAR(50),

    -- Precio del producto con 2 decimales
    precio DECIMAL(10,2),

    -- Cantidad disponible en inventario
    stock INT
);

-- =========================
-- TABLA PEDIDO
-- Guarda la información de los pedidos
-- =========================
CREATE TABLE Pedido(

    -- Identificador único del pedido
    idPedido INT PRIMARY KEY,

    -- Fecha en que se realizó el pedido
    fecha VARCHAR(20),

    -- Cliente que realizó el pedido
    idCliente INT,

    -- Monto total del pedido
    total DECIMAL(10,2)
);