-- ===============================================
-- DATOS DE PRUEBA PARA TESTING
-- Sistema de Gestión para Confecciones Soledad
-- ===============================================
-- 
-- Este script inserta datos de prueba para poder
-- probar todos los comandos del sistema
-- 
-- IMPORTANTE: Ejecutar DESPUÉS de schema.sql
-- ===============================================

-- Limpiar datos de prueba anteriores (opcional)
-- DELETE FROM portafolio_items WHERE portafolio_id > 0;
-- DELETE FROM resenas WHERE resena_id > 0;
-- DELETE FROM pagos WHERE pago_id > 0;
-- DELETE FROM movimientos_inventario WHERE movimiento_id > 0;
-- DELETE FROM inventario_items WHERE item_id > 0;
-- DELETE FROM pedidos WHERE pedido_id > 0;
-- DELETE FROM promociones WHERE promocion_id > 0;
-- DELETE FROM usuarios WHERE usuario_id > 1; -- Mantener al propietario

-- ===============================================
-- CU1: USUARIOS DE PRUEBA
-- ===============================================

-- El usuario ID 1 (Soledad Propietaria) ya existe del schema.sql

-- Insertar ayudantes
INSERT INTO usuarios (nombre_completo, email, password_hash, rol, telefono) VALUES
('Ana Martinez', 'ana.martinez@gmail.com', 'hash_test', 'AYUDANTE', '72111111'),
('Lucia Fernandez', 'lucia.fernandez@gmail.com', 'hash_test', 'AYUDANTE', '72222222');

-- Insertar clientes de prueba
INSERT INTO usuarios (nombre_completo, email, password_hash, rol, telefono) VALUES
('Maria Gonzalez', 'maria.gonzalez@gmail.com', NULL, 'CLIENTE', '73334444'),
('Juan Perez', 'juan.perez@gmail.com', NULL, 'CLIENTE', '73445555'),
('Carmen Rodriguez', 'carmen.rodriguez@gmail.com', NULL, 'CLIENTE', '73556666'),
('Pedro Sanchez', 'pedro.sanchez@gmail.com', NULL, 'CLIENTE', '73667777'),
('Laura Torres', 'laura.torres@gmail.com', NULL, 'CLIENTE', '73778888'),
('Roberto Morales', 'roberto.morales@gmail.com', NULL, 'CLIENTE', '73889999'),
('Sofia Vargas', 'sofia.vargas@gmail.com', NULL, 'CLIENTE', '73990000');

-- Resultado: 
-- ID 1: Soledad (PROPIETARIO)
-- ID 2-3: Ana y Lucia (AYUDANTES)
-- ID 4-10: Clientes de prueba

-- ===============================================
-- CU5: PROMOCIONES DE PRUEBA
-- ===============================================

INSERT INTO promociones (codigo, descripcion, tipo_descuento, valor_descuento, fecha_inicio, fecha_fin, activa) VALUES
('PRIMERAVEZ15', '15% descuento para clientes nuevos', 'PORCENTAJE', 15.00, '2025-01-01', '2025-12-31', TRUE),
('VERANO2025', 'Promoción de verano', 'PORCENTAJE', 20.00, '2025-12-01', '2026-03-31', TRUE),
('DESCUENTO50', 'Descuento fijo de 50 Bs', 'MONTO_FIJO', 50.00, '2025-11-01', '2025-11-30', TRUE);

-- Resultado:
-- ID 1: PRIMERAVEZ15 (15% todo el año)
-- ID 2: VERANO2025 (20% verano)
-- ID 3: DESCUENTO50 (Bs. 50 fijos)

-- ===============================================
-- CU3: PEDIDOS DE PRUEBA
-- ===============================================

-- Pedido 1: Arreglo simple - ENTREGADO (para tener histórico)
INSERT INTO pedidos (
    cliente_id, ayudante_id, tipo_servicio, descripcion_prenda, 
    estado, fecha_solicitud, fecha_entrega_estimada, fecha_entregado,
    presupuesto_total, costo_materiales_total, promocion_id, monto_descuento
) VALUES (
    4, 2, 'ARREGLO', 'Basta de pantalon jean azul',
    'ENTREGADO', '2025-11-01 10:00:00', '2025-11-03', '2025-11-03 16:00:00',
    50.00, 5.00, NULL, 0.00
);

-- Pedido 2: Confección compleja - EN_PROCESO
INSERT INTO pedidos (
    cliente_id, ayudante_id, tipo_servicio, descripcion_prenda,
    estado, fecha_solicitud, fecha_entrega_estimada,
    presupuesto_total, costo_materiales_total, promocion_id, monto_descuento
) VALUES (
    5, 3, 'CONFECCION', 'Vestido de fiesta color rojo talla M',
    'EN_PROCESO', '2025-11-05 14:30:00', '2025-11-20',
    350.00, 120.00, 1, 52.50
);

-- Pedido 3: Arreglo urgente - APROBADO (esperando inicio)
INSERT INTO pedidos (
    cliente_id, ayudante_id, tipo_servicio, descripcion_prenda,
    estado, fecha_solicitud, fecha_entrega_estimada,
    presupuesto_total, costo_materiales_total
) VALUES (
    6, NULL, 'ARREGLO', 'Arreglo de camisa - ajustar mangas',
    'APROBADO', '2025-11-10 09:00:00', '2025-11-15',
    40.00, 0.00
);

-- Pedido 4: Pendiente de aprobación
INSERT INTO pedidos (
    cliente_id, tipo_servicio, descripcion_prenda,
    estado, fecha_solicitud, fecha_entrega_estimada,
    presupuesto_total, costo_materiales_total
) VALUES (
    7, 'CONFECCION', 'Traje completo para evento corporativo',
    'PENDIENTE_PRESUPUESTO', '2025-11-12 11:00:00', '2025-11-28',
    800.00, 0.00
);

-- Pedido 5: Listo para entrega
INSERT INTO pedidos (
    cliente_id, ayudante_id, tipo_servicio, descripcion_prenda,
    estado, fecha_solicitud, fecha_entrega_estimada,
    presupuesto_total, costo_materiales_total
) VALUES (
    8, 2, 'ARREGLO', 'Dobladillo de falda',
    'LISTO_ENTREGA', '2025-11-09 08:00:00', '2025-11-14',
    60.00, 8.00
);

-- Resultado:
-- Pedido 1: ENTREGADO (histórico)
-- Pedido 2: EN_PROCESO (María González)
-- Pedido 3: APROBADO (Carmen Rodriguez)
-- Pedido 4: PENDIENTE_PRESUPUESTO (Pedro Sanchez)
-- Pedido 5: LISTO_ENTREGA (Laura Torres)

-- ===============================================
-- CU4: INVENTARIO DE PRUEBA
-- ===============================================

-- Crear ítems de inventario
INSERT INTO inventario_items (nombre, stock_actual, unidad_medida, costo_promedio_ponderado) VALUES
('Hilo poliester negro', 15.00, 'CONO', 8.00),
('Hilo poliester blanco', 12.00, 'CONO', 8.00),
('Hilo poliester azul marino', 5.00, 'CONO', 8.50),
('Tela jean azul', 25.00, 'METRO', 45.00),
('Tela algodon blanca', 18.00, 'METRO', 35.00),
('Tela saten roja', 8.00, 'METRO', 65.00),
('Cierres metalicos 20cm', 50.00, 'UNIDAD', 3.50),
('Botones variados', 200.00, 'UNIDAD', 0.50),
('Entretela', 30.00, 'METRO', 12.00),
('Elastico 2cm', 40.00, 'METRO', 2.50);

-- Resultado:
-- 10 ítems de inventario listos para usar

-- ===============================================
-- CU4: MOVIMIENTOS DE INVENTARIO
-- ===============================================

-- Movimientos de ingreso (compras)
INSERT INTO movimientos_inventario (item_id, tipo, cantidad, costo_unitario_ingreso, fecha, usuario_id) VALUES
(1, 'INGRESO', 20.00, 8.00, '2025-11-01 10:00:00', 1),
(4, 'INGRESO', 30.00, 45.00, '2025-11-01 10:30:00', 1),
(5, 'INGRESO', 25.00, 35.00, '2025-11-02 11:00:00', 1);

-- Movimientos de salida (uso en pedidos)
INSERT INTO movimientos_inventario (item_id, pedido_id, tipo, cantidad, fecha, usuario_id) VALUES
(1, 1, 'SALIDA_PEDIDO', 0.1, '2025-11-01 14:00:00', 2),
(4, 1, 'SALIDA_PEDIDO', 0.5, '2025-11-01 14:10:00', 2),
(6, 2, 'SALIDA_PEDIDO', 3.5, '2025-11-05 16:00:00', 3),
(1, 2, 'SALIDA_PEDIDO', 1.0, '2025-11-05 16:30:00', 3);

-- ===============================================
-- CU7: PAGOS DE PRUEBA
-- ===============================================

-- Pago completo del pedido 1
INSERT INTO pagos (pedido_id, monto, metodo_pago, fecha_pago, confirmado_por_id) VALUES
(1, 50.00, 'Efectivo', '2025-11-03 16:00:00', 2);

-- Pago parcial del pedido 2 (anticipo)
INSERT INTO pagos (pedido_id, monto, metodo_pago, fecha_pago, confirmado_por_id) VALUES
(2, 175.00, 'QR', '2025-11-06 10:00:00', 1);

-- Pago del pedido 5
INSERT INTO pagos (pedido_id, monto, metodo_pago, fecha_pago, confirmado_por_id) VALUES
(5, 60.00, 'Transferencia', '2025-11-10 17:00:00', 2);

-- Resultado:
-- Pedido 1: Pagado completo (Bs. 50)
-- Pedido 2: Pagado parcial (Bs. 175 de 297.50)
-- Pedido 5: Pagado completo (Bs. 60)

-- ===============================================
-- CU6: RESEÑAS DE PRUEBA
-- ===============================================

-- Reseña del pedido 1 (publicada)
INSERT INTO resenas (pedido_id, cliente_id, calificacion, comentario, fecha, publicada) VALUES
(1, 4, 5, 'Excelente trabajo, muy rapido y de calidad', '2025-11-04 09:00:00', TRUE);

-- Reseña pendiente de aprobación
INSERT INTO resenas (pedido_id, cliente_id, calificacion, comentario, fecha, publicada) VALUES
(5, 8, 5, 'Muy profesional, lo recomiendo', '2025-11-13 20:00:00', FALSE);

-- ===============================================
-- CU2: PORTAFOLIO DE PRUEBA
-- ===============================================

INSERT INTO portafolio_items (pedido_id, titulo, descripcion, imagen_url_principal, imagen_url_antes, imagen_url_despues, publicado) VALUES
(1, 'Arreglo de pantalon jean', 'Dobladillo perfecto con acabado profesional', 
 'https://via.placeholder.com/400x300.png?text=Pantalon+Principal',
 'https://via.placeholder.com/400x300.png?text=Antes',
 'https://via.placeholder.com/400x300.png?text=Despues', TRUE);

INSERT INTO portafolio_items (pedido_id, titulo, descripcion, imagen_url_principal, imagen_url_antes, imagen_url_despues, publicado) VALUES
(NULL, 'Vestido de novia personalizado', 'Confección completa con detalles bordados',
 'https://via.placeholder.com/400x300.png?text=Vestido+Novia',
 'https://via.placeholder.com/400x300.png?text=Diseño',
 'https://via.placeholder.com/400x300.png?text=Resultado', TRUE);

-- ===============================================
-- VERIFICACIÓN DE DATOS INSERTADOS
-- ===============================================

-- Contar registros por tabla
SELECT 'Usuarios' as tabla, COUNT(*) as cantidad FROM usuarios
UNION ALL
SELECT 'Promociones', COUNT(*) FROM promociones
UNION ALL
SELECT 'Pedidos', COUNT(*) FROM pedidos
UNION ALL
SELECT 'Inventario Items', COUNT(*) FROM inventario_items
UNION ALL
SELECT 'Movimientos', COUNT(*) FROM movimientos_inventario
UNION ALL
SELECT 'Pagos', COUNT(*) FROM pagos
UNION ALL
SELECT 'Reseñas', COUNT(*) FROM resenas
UNION ALL
SELECT 'Portafolio', COUNT(*) FROM portafolio_items;

-- ===============================================
-- RESULTADO ESPERADO:
-- ===============================================
-- 
-- Usuarios: 10 (1 propietario + 2 ayudantes + 7 clientes)
-- Promociones: 3
-- Pedidos: 5 (en diferentes estados)
-- Inventario Items: 10
-- Movimientos: 7 (3 ingresos + 4 salidas)
-- Pagos: 3
-- Reseñas: 2 (1 publicada + 1 pendiente)
-- Portafolio: 2
-- 
-- ===============================================

-- ===============================================
-- COMANDOS PARA PROBAR DESPUÉS DE INSERTAR
-- ===============================================
--
-- Envía estos comandos por correo a: grupo07sa@tecnoweb.org.bo
--
-- 1. Ver todos los usuarios:
--    LISUSR[*]
--
-- 2. Ver todos los pedidos:
--    LISPED[*]
--
-- 3. Ver inventario:
--    LISINV[*]
--
-- 4. Ver dashboard:
--    DASHB[*]
--    Debería mostrar:
--    - Pendientes: 1
--    - Aprobados: 1
--    - En Proceso: 1
--    - Listos: 1
--    - Entregados: 1
--
-- 5. Buscar un pedido específico:
--    BUSPED["2"]
--
-- 6. Ver pagos de un pedido:
--    LISPAG["1"]
--
-- 7. Ver reseñas publicadas:
--    LISRES[*]
--    Debería mostrar 1 reseña de 5 estrellas
--
-- 8. Ver promociones:
--    LISPRO[*]
--
-- 9. Ver portafolio:
--    LISPOR[*]
--
-- 10. Reporte de rentabilidad del mes:
--     REPREN["2025-11-01","2025-11-30"]
--
-- ===============================================

-- ===============================================
-- QUERIES ÚTILES PARA VERIFICAR
-- ===============================================

-- Ver pedidos con sus clientes
SELECT 
    p.pedido_id,
    u.nombre_completo as cliente,
    p.tipo_servicio,
    p.estado,
    p.presupuesto_total,
    p.fecha_entrega_estimada
FROM pedidos p
JOIN usuarios u ON p.cliente_id = u.usuario_id
ORDER BY p.pedido_id;

-- Ver inventario con stock actual
SELECT 
    item_id,
    nombre,
    stock_actual,
    unidad_medida,
    costo_promedio_ponderado,
    (stock_actual * costo_promedio_ponderado) as valor_total
FROM inventario_items
ORDER BY valor_total DESC;

-- Ver pagos por pedido
SELECT 
    pg.pedido_id,
    p.descripcion_prenda,
    p.presupuesto_total,
    SUM(pg.monto) as total_pagado,
    p.presupuesto_total - SUM(pg.monto) as saldo_pendiente
FROM pagos pg
JOIN pedidos p ON pg.pedido_id = p.pedido_id
GROUP BY pg.pedido_id, p.descripcion_prenda, p.presupuesto_total;

-- Ver reseñas con pedidos y clientes
SELECT 
    r.resena_id,
    p.pedido_id,
    u.nombre_completo as cliente,
    r.calificacion,
    r.comentario,
    r.publicada
FROM resenas r
JOIN pedidos p ON r.pedido_id = p.pedido_id
JOIN usuarios u ON r.cliente_id = u.usuario_id;

-- ===============================================
-- CÓMO EJECUTAR ESTE SCRIPT
-- ===============================================
--
-- Opción 1: Desde psql
-- psql -h www.tecnoweb.org.bo -U grupo07sa -d db_grupo07sa -f datos_prueba.sql
--
-- Opción 2: Desde pgAdmin
-- 1. Conectar a www.tecnoweb.org.bo
-- 2. Abrir Query Tool
-- 3. Copiar y pegar este script
-- 4. Ejecutar (F5)
--
-- Opción 3: Desde la aplicación
-- El sistema usa Hibernate con ddl-auto=update
-- Así que las tablas se crean automáticamente
-- Solo necesitas ejecutar este script una vez
--
-- ===============================================

COMMIT;

-- Mensaje de éxito
SELECT '✅ Datos de prueba insertados correctamente' as status;


