-- ===============================================
-- SCRIPT DE CREACIÓN DE BASE DE DATOS
-- Sistema de Gestión para Confecciones Soledad
-- ===============================================

-- Borra las tablas si ya existen (para poder correr el script varias veces)
DROP TABLE IF EXISTS portafolio_items, resenas, pagos, movimientos_inventario, inventario_items, pedidos, promociones, usuarios CASCADE;

-- CU1: Tabla de Usuarios
CREATE TABLE usuarios (
    usuario_id SERIAL PRIMARY KEY,
    nombre_completo VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE,
    password_hash VARCHAR(255), -- NULO si es cliente SSO
    rol VARCHAR(20) NOT NULL CHECK (rol IN ('PROPIETARIO', 'AYUDANTE', 'CLIENTE')),
    sso_provider VARCHAR(50), -- Ej: 'google', 'facebook'
    sso_id VARCHAR(255), -- ID que da el proveedor
    telefono VARCHAR(20),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- CU5: Tabla de Promociones
CREATE TABLE promociones (
    promocion_id SERIAL PRIMARY KEY,
    codigo VARCHAR(50) NOT NULL UNIQUE,
    descripcion TEXT,
    tipo_descuento VARCHAR(20) NOT NULL CHECK (tipo_descuento IN ('PORCENTAJE', 'MONTO_FIJO')),
    valor_descuento DECIMAL(10, 2) NOT NULL,
    fecha_inicio DATE NOT NULL,
    fecha_fin DATE NOT NULL,
    activa BOOLEAN DEFAULT TRUE
);

-- CU3: Tabla de Pedidos (La tabla central)
CREATE TABLE pedidos (
    pedido_id SERIAL PRIMARY KEY,
    cliente_id INT NOT NULL REFERENCES usuarios(usuario_id),
    ayudante_id INT REFERENCES usuarios(usuario_id), -- Quién está asignado (NULO si es la propietaria)
    
    tipo_servicio VARCHAR(20) NOT NULL CHECK (tipo_servicio IN ('ARREGLO', 'CONFECCION')),
    descripcion_prenda TEXT NOT NULL,
    estado VARCHAR(30) NOT NULL DEFAULT 'PENDIENTE_PRESUPUESTO' 
        CHECK (estado IN ('PENDIENTE_PRESUPUESTO', 'APROBADO', 'EN_PROCESO', 'LISTO_ENTREGA', 'ENTREGADO', 'CANCELADO')),
    
    fecha_solicitud TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_entrega_estimada DATE,
    fecha_entregado TIMESTAMP,
    
    presupuesto_total DECIMAL(10, 2) NOT NULL,
    costo_materiales_total DECIMAL(10, 2) DEFAULT 0.00,
    
    promocion_id INT REFERENCES promociones(promocion_id),
    monto_descuento DECIMAL(10, 2) DEFAULT 0.00
);

-- CU4: Tabla de Ítems de Inventario
CREATE TABLE inventario_items (
    item_id SERIAL PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    stock_actual DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    unidad_medida VARCHAR(20) NOT NULL,
    costo_promedio_ponderado DECIMAL(10, 2) NOT NULL DEFAULT 0.00
);

-- CU4: Tabla de Movimientos de Inventario (Entradas y Salidas)
CREATE TABLE movimientos_inventario (
    movimiento_id SERIAL PRIMARY KEY,
    item_id INT NOT NULL REFERENCES inventario_items(item_id),
    pedido_id INT REFERENCES pedidos(pedido_id), -- NULO si es un ingreso/compra
    tipo VARCHAR(20) NOT NULL CHECK (tipo IN ('INGRESO', 'SALIDA_PEDIDO', 'AJUSTE')),
    cantidad DECIMAL(10, 2) NOT NULL,
    costo_unitario_ingreso DECIMAL(10, 2), -- A cuánto se compró este lote (solo para INGRESOS)
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    usuario_id INT REFERENCES usuarios(usuario_id) -- Quién registró el movimiento
);

-- CU7: Tabla de Pagos
CREATE TABLE pagos (
    pago_id SERIAL PRIMARY KEY,
    pedido_id INT NOT NULL REFERENCES pedidos(pedido_id) ON DELETE CASCADE,
    monto DECIMAL(10, 2) NOT NULL,
    metodo_pago VARCHAR(50) NOT NULL, -- Ej: 'Efectivo', 'QR'
    fecha_pago TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    confirmado_por_id INT REFERENCES usuarios(usuario_id)
);

-- CU6: Tabla de Reseñas
CREATE TABLE resenas (
    resena_id SERIAL PRIMARY KEY,
    pedido_id INT NOT NULL REFERENCES pedidos(pedido_id) UNIQUE, -- 1 reseña por pedido
    cliente_id INT NOT NULL REFERENCES usuarios(usuario_id),
    calificacion INT NOT NULL CHECK (calificacion >= 1 AND calificacion <= 5),
    comentario TEXT,
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    publicada BOOLEAN DEFAULT FALSE
);

-- CU2: Tabla de Portafolio
CREATE TABLE portafolio_items (
    portafolio_id SERIAL PRIMARY KEY,
    pedido_id INT REFERENCES pedidos(pedido_id), -- Opcional
    titulo VARCHAR(255) NOT NULL,
    descripcion TEXT,
    imagen_url_principal VARCHAR(255) NOT NULL,
    imagen_url_antes VARCHAR(255),
    imagen_url_despues VARCHAR(255),
    publicado BOOLEAN DEFAULT TRUE
);

-- Índices para mejorar el rendimiento de las búsquedas
CREATE INDEX idx_pedidos_cliente ON pedidos(cliente_id);
CREATE INDEX idx_pedidos_estado ON pedidos(estado);
CREATE INDEX idx_movimientos_item ON movimientos_inventario(item_id);
CREATE INDEX idx_pagos_pedido ON pagos(pedido_id);

-- Datos de prueba básicos
INSERT INTO usuarios (nombre_completo, email, password_hash, rol, telefono) VALUES
('Soledad Propietaria', 'soledad@confecciones.com', 'hash_password', 'PROPIETARIO', '71234567');

