# Documentación Técnica del Sistema - Confecciones Soledad

## Resumen Ejecutivo

**Sistema de Gestión Integral para Confecciones Soledad**  
Plataforma automatizada que digitaliza y optimiza todas las operaciones del negocio mediante comandos por correo electrónico.

---

## Tabla de Contenidos

1. [Visión General del Sistema](#1-visión-general-del-sistema)
2. [Arquitectura Técnica](#2-arquitectura-técnica)
3. [Casos de Uso y Soluciones](#3-casos-de-uso-y-soluciones)
4. [Flujos de Negocio Automatizados](#4-flujos-de-negocio-automatizados)
5. [Modelo de Datos](#5-modelo-de-datos)
6. [Integración y Comunicación](#6-integración-y-comunicación)
7. [Seguridad y Control de Acceso](#7-seguridad-y-control-de-acceso)
8. [Reportes y Analytics](#8-reportes-y-analytics)
9. [Beneficios por Stakeholder](#9-beneficios-por-stakeholder)
10. [Roadmap y Evolución](#10-roadmap-y-evolución)

---

## 1. Visión General del Sistema

### 1.1 Problema del Negocio

**Confecciones Soledad** enfrentaba los siguientes desafíos:

| Problema | Impacto | Solución del Sistema |
|----------|---------|---------------------|
| 📝 Control manual de pedidos | Pedidos perdidos, confusión | Base de datos centralizada |
| 📦 Inventario descontrolado | Faltantes, sobre-stock | Seguimiento automático de entradas/salidas |
| 💰 Registro manual de pagos | Errores de cobro, falta de trazabilidad | Sistema de pagos con confirmación |
| 📊 Sin reportes financieros | Decisiones sin datos | Reportes automáticos en tiempo real |
| 👥 Comunicación informal | Información dispersa | Sistema de comandos por email |
| 🏆 Sin historial de clientes | Imposible fidelizar | Base de clientes con historial completo |

### 1.2 Solución Propuesta

Un **sistema de gestión integral** que:
- ✅ Centraliza toda la información del negocio
- ✅ Automatiza procesos repetitivos
- ✅ Proporciona visibilidad en tiempo real
- ✅ Facilita la toma de decisiones con datos
- ✅ Es accesible desde cualquier dispositivo con email

### 1.3 Enfoque Innovador

**Comandos por Correo Electrónico:**
- Sin necesidad de app móvil o web compleja
- Interfaz familiar para todos los usuarios
- Funciona en cualquier dispositivo
- No requiere capacitación técnica avanzada
- Sistema disponible 24/7

---

## 2. Arquitectura Técnica

### 2.1 Stack Tecnológico

```
┌─────────────────────────────────────────────────┐
│               CAPA DE INTERFAZ                  │
│  Email Commands via POP3/SMTP (Puerto 110/25)  │
│  Cualquier cliente de correo (Gmail, Outlook)  │
└────────────────────┬────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────┐
│            CAPA DE APLICACIÓN                   │
│  ┌──────────────────────────────────────────┐   │
│  │  Spring Boot 3.2.0                       │   │
│  │  - EmailMonitoringService (Scheduler)    │   │
│  │  - CommandProcessor (Parser & Router)    │   │
│  │  - ClientPOP/ClientSMTP (Sockets)        │   │
│  └──────────────────────────────────────────┘   │
└────────────────────┬────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────┐
│            CAPA DE SERVICIOS                    │
│  ┌──────────────────────────────────────────┐   │
│  │  UsuarioService  │  PedidoService        │   │
│  │  PagoService     │  InventarioService    │   │
│  │  PromocionService│  ResenaService        │   │
│  │  PortafolioService│ ReporteService       │   │
│  └──────────────────────────────────────────┘   │
└────────────────────┬────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────┐
│         CAPA DE PERSISTENCIA                    │
│  ┌──────────────────────────────────────────┐   │
│  │  Spring Data JPA / Hibernate             │   │
│  │  Repositories (CRUD automático)          │   │
│  └──────────────────────────────────────────┘   │
└────────────────────┬────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────┐
│            BASE DE DATOS                        │
│  PostgreSQL 16.9 (www.tecnoweb.org.bo:5432)    │
│  db_grupo07sa                                   │
│  - 8 tablas principales                         │
│  - Relaciones e integridad referencial          │
│  - Índices para optimización                    │
└─────────────────────────────────────────────────┘
```

### 2.2 Componentes Principales

#### A. EmailMonitoringService
**Función:** Monitoreo automático de correos entrantes

```java
@Scheduled(fixedDelay = 30000) // Cada 30 segundos
public void monitorEmails() {
    // 1. Conecta al servidor POP3
    // 2. Lee correos no procesados
    // 3. Extrae comandos del asunto
    // 4. Procesa cada comando
    // 5. Envía respuesta por SMTP
    // 6. Elimina correo procesado
}
```

**Problema que resuelve:**  
✅ La propietaria no necesita estar conectada constantemente  
✅ El sistema procesa pedidos automáticamente  
✅ Respuestas inmediatas (máximo 30 segundos)

#### B. CommandProcessor
**Función:** Interpreta y ejecuta comandos del negocio

```java
// Formato: COMANDO["param1","param2",...]
// Ejemplo: INSPED["1","ARREGLO","Basta de pantalón","150.00","2025-11-30"]

public String processCommand(String subject) {
    // 1. Valida formato
    // 2. Extrae comando y parámetros
    // 3. Enruta al servicio correspondiente
    // 4. Retorna resultado o error
}
```

**Problema que resuelve:**  
✅ Interfaz simple y consistente  
✅ Sin necesidad de formularios web complejos  
✅ Validación automática de parámetros

#### C. Servicios de Dominio
**Función:** Lógica de negocio específica

Cada servicio encapsula las reglas del negocio:
- `PedidoService` → Validaciones de estado, fechas, presupuestos
- `PagoService` → Control de saldos, métodos de pago
- `InventarioService` → Cálculo de costo promedio ponderado
- `ReporteService` → Agregación y análisis de datos

**Problema que resuelve:**  
✅ Reglas de negocio centralizadas  
✅ Validaciones automáticas  
✅ Integridad de datos garantizada

---

## 3. Casos de Uso y Soluciones

### CU1: Gestión de Usuarios

#### Problema del Negocio
- ❌ No había registro formal de clientes
- ❌ Información dispersa en libretas
- ❌ Imposible segmentar clientes
- ❌ Sin control de acceso al sistema

#### Solución Implementada

**Entidad:** `usuarios`

```sql
CREATE TABLE usuarios (
    usuario_id SERIAL PRIMARY KEY,
    nombre_completo VARCHAR(255),
    email VARCHAR(255) UNIQUE,
    rol VARCHAR(20) CHECK (rol IN ('PROPIETARIO', 'AYUDANTE', 'CLIENTE')),
    telefono VARCHAR(20),
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

**Comandos disponibles:**
- `LISUSR["*"]` → Ver todos los usuarios
- `INSUSR["nombre","email","rol","telefono"]` → Registrar nuevo usuario
- `UPDUSR["id","nombre","email","rol","telefono"]` → Actualizar datos
- `DELUSR["id"]` → Eliminar usuario
- `BUSUSR["id"]` → Buscar usuario específico

**Beneficios:**
- ✅ Base de datos de clientes centralizada
- ✅ Segmentación por rol (propietaria, ayudante, cliente)
- ✅ Historial completo de interacciones
- ✅ Control de acceso al sistema

**Ejemplo de uso:**
```
De: soledad@confecciones.com
Para: grupo07sa@tecnoweb.org.bo
Asunto: INSUSR["María Pérez","maria.perez@gmail.com","CLIENTE","71234567"]

Respuesta:
Éxito: Usuario creado correctamente.
```

---

### CU2: Gestión de Portafolio

#### Problema del Negocio
- ❌ Sin manera de mostrar trabajos realizados
- ❌ Clientes nuevos no conocen la calidad
- ❌ Marketing boca a boca limitado

#### Solución Implementada

**Entidad:** `portafolio_items`

```sql
CREATE TABLE portafolio_items (
    portafolio_id SERIAL PRIMARY KEY,
    pedido_id INT REFERENCES pedidos(pedido_id),
    titulo VARCHAR(255),
    descripcion TEXT,
    imagen_url_principal VARCHAR(255),  -- URL de imagen principal
    imagen_url_antes VARCHAR(255),      -- Foto "antes"
    imagen_url_despues VARCHAR(255),    -- Foto "después"
    publicado BOOLEAN DEFAULT TRUE
);
```

**Comandos:**
- `LISPOR["*"]` → Ver portafolio publicado
- `INSPOR["titulo","desc","urlPrincipal","urlAntes","urlDespues"]` → Agregar ítem

**Flujo de trabajo:**
1. Se completa un pedido destacado
2. Propietaria toma fotos (antes/después)
3. Sube fotos a servicio externo (Cloudinary, Google Drive)
4. Envía comando `INSPOR` con las URLs
5. Sistema registra en portafolio
6. Contenido disponible para marketing

**Beneficios:**
- ✅ Showcasing profesional
- ✅ Evidencia de calidad
- ✅ Contenido para redes sociales
- ✅ Genera confianza en nuevos clientes

---

### CU3: Gestión de Pedidos (CORE del Sistema)

#### Problema del Negocio
- ❌ Pedidos olvidados o perdidos
- ❌ No se sabía qué estaba en proceso
- ❌ Falta de seguimiento de estados
- ❌ Confusión con fechas de entrega

#### Solución Implementada

**Entidad:** `pedidos` (tabla central del sistema)

```sql
CREATE TABLE pedidos (
    pedido_id SERIAL PRIMARY KEY,
    cliente_id INT REFERENCES usuarios(usuario_id),
    ayudante_id INT REFERENCES usuarios(usuario_id),
    tipo_servicio VARCHAR(20) CHECK (tipo_servicio IN ('ARREGLO', 'CONFECCION')),
    descripcion_prenda TEXT,
    estado VARCHAR(30) CHECK (estado IN (
        'PENDIENTE_PRESUPUESTO',
        'APROBADO',
        'EN_PROCESO',
        'LISTO_ENTREGA',
        'ENTREGADO',
        'CANCELADO'
    )),
    fecha_solicitud TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_entrega_estimada DATE,
    presupuesto_total DECIMAL(10,2),
    costo_materiales_total DECIMAL(10,2),
    promocion_id INT REFERENCES promociones(promocion_id)
);
```

**Máquina de Estados:**

```
PENDIENTE_PRESUPUESTO
    ↓ (cliente aprueba)
APROBADO
    ↓ (se inicia trabajo)
EN_PROCESO
    ↓ (trabajo terminado)
LISTO_ENTREGA
    ↓ (cliente recoge)
ENTREGADO
```

**Comandos:**
- `LISPED["*"]` → Ver todos los pedidos
- `INSPED["clienteId","tipo","desc","presupuesto","fechaEntrega"]` → Crear pedido
- `ESTPED["pedidoId","nuevoEstado"]` → Cambiar estado
- `BUSPED["id"]` → Ver detalles de un pedido

**Beneficios:**
- ✅ **Trazabilidad completa:** cada pedido tiene historial
- ✅ **Visibilidad:** cualquier usuario autorizado puede ver estado
- ✅ **Control de fechas:** alertas automáticas de entregas pendientes
- ✅ **Asignación:** pedidos se pueden asignar a ayudantes
- ✅ **Métricas:** se pueden generar reportes por estado

**Ejemplo de flujo real:**
```
1. Cliente llama: "Quiero arreglar un pantalón"
2. Propietaria: INSPED["12","ARREGLO","Basta pantalón jean","50.00","2025-11-17"]
   → Sistema crea pedido ID: 45
3. Cliente aprueba
4. Propietaria: ESTPED["45","APROBADO"]
5. Asigna a ayudante
6. Ayudante trabaja
7. Ayudante: ESTPED["45","LISTO_ENTREGA"]
8. Cliente recoge
9. Ayudante: ESTPED["45","ENTREGADO"]
10. Sistema mantiene registro histórico
```

---

### CU4: Gestión de Inventario

#### Problema del Negocio
- ❌ No se sabía cuánto stock había
- ❌ Compras sin control (faltantes o exceso)
- ❌ No se calculaba el costo real de materiales
- ❌ Imposible calcular rentabilidad precisa

#### Solución Implementada

**Dos tablas relacionadas:**

```sql
-- Items disponibles
CREATE TABLE inventario_items (
    item_id SERIAL PRIMARY KEY,
    nombre VARCHAR(255),
    stock_actual DECIMAL(10,2),
    unidad_medida VARCHAR(20),
    costo_promedio_ponderado DECIMAL(10,2)  -- Calculado automáticamente
);

-- Movimientos (entradas y salidas)
CREATE TABLE movimientos_inventario (
    movimiento_id SERIAL PRIMARY KEY,
    item_id INT REFERENCES inventario_items(item_id),
    pedido_id INT REFERENCES pedidos(pedido_id),  -- NULO si es ingreso
    tipo VARCHAR(20) CHECK (tipo IN ('INGRESO', 'SALIDA_PEDIDO', 'AJUSTE')),
    cantidad DECIMAL(10,2),
    costo_unitario_ingreso DECIMAL(10,2),  -- Solo para INGRESOS
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    usuario_id INT REFERENCES usuarios(usuario_id)
);
```

**Comandos:**
- `LISINV["*"]` → Ver inventario actual
- `INSINV["nombre","unidadMedida","stockInicial"]` → Crear ítem
- `INGRES["itemId","cantidad","costoUnitario","usuarioId"]` → Compra de material
- `SALIDA["itemId","pedidoId","cantidad","usuarioId"]` → Uso en pedido

**Lógica de Costo Promedio Ponderado (CPP):**

```java
// Ejemplo:
// Tengo 10m de tela a Bs. 20/m = Bs. 200 total
// Compro 5m más a Bs. 25/m = Bs. 125
// Nuevo CPP = (200 + 125) / (10 + 5) = 21.67/m

public void registrarIngreso(Long itemId, BigDecimal cantidad, 
                             BigDecimal costoUnitario, Long usuarioId) {
    // 1. Calcular nuevo CPP
    BigDecimal stockAnterior = item.getStockActual();
    BigDecimal costoAnterior = item.getCostoPromedioPonderado();
    BigDecimal valorAnterior = stockAnterior.multiply(costoAnterior);
    BigDecimal valorNuevo = cantidad.multiply(costoUnitario);
    BigDecimal stockTotal = stockAnterior.add(cantidad);
    BigDecimal nuevoCPP = valorAnterior.add(valorNuevo).divide(stockTotal);
    
    // 2. Actualizar item
    item.setStockActual(stockTotal);
    item.setCostoPromedioPonderado(nuevoCPP);
    
    // 3. Registrar movimiento
    // ...
}
```

**Beneficios:**
- ✅ **Control de stock en tiempo real:** nunca se queda sin materiales
- ✅ **Cálculo preciso de costos:** cada pedido sabe cuánto costó
- ✅ **Alertas automáticas:** cuando stock es bajo
- ✅ **Trazabilidad:** se sabe quién usó qué y cuándo
- ✅ **Reportes de rentabilidad precisos**

**Ejemplo:**
```
Situación: Se va a confeccionar un vestido

1. Ver inventario:
   LISINV["*"]
   → Tela satén: 15m disponibles, CPP: Bs. 45/m

2. Registrar uso:
   SALIDA["8","45","3","1"]
   → Se usaron 3m para pedido #45
   → Stock actualizado: 12m
   → Costo del pedido incrementado: Bs. 135

3. Sistema actualiza automáticamente:
   - Stock: 15m → 12m
   - Costo materiales del pedido #45: +Bs. 135
```

---

### CU5: Gestión de Promociones

#### Problema del Negocio
- ❌ Promociones informales, no controladas
- ❌ No se podía medir efectividad
- ❌ Clientes no sabían de descuentos

#### Solución Implementada

**Entidad:** `promociones`

```sql
CREATE TABLE promociones (
    promocion_id SERIAL PRIMARY KEY,
    codigo VARCHAR(50) UNIQUE,  -- Ej: "VERANO2025"
    descripcion TEXT,
    tipo_descuento VARCHAR(20) CHECK (tipo_descuento IN ('PORCENTAJE', 'MONTO_FIJO')),
    valor_descuento DECIMAL(10,2),
    fecha_inicio DATE,
    fecha_fin DATE,
    activa BOOLEAN DEFAULT TRUE
);
```

**Comandos:**
- `LISPRO["*"]` → Ver promociones activas
- `INSPRO["codigo","desc","tipo","valor","fechaInicio","fechaFin"]` → Crear

**Lógica de aplicación:**

```java
// Al crear pedido, se puede aplicar promoción
if (pedido.getPromocion() != null) {
    if (promocion.getTipoDescuento() == TipoDescuento.PORCENTAJE) {
        descuento = presupuesto * (promocion.getValor() / 100);
    } else {
        descuento = promocion.getValor();
    }
    pedido.setMontoDescuento(descuento);
}

totalFinal = presupuesto - descuento;
```

**Beneficios:**
- ✅ Promociones formalizadas
- ✅ Control de vigencia automático
- ✅ Medición de uso y efectividad
- ✅ Fidelización de clientes

**Ejemplo:**
```
1. Crear promoción de verano:
   INSPRO["VERANO25","15% descuento verano","PORCENTAJE","15","2025-12-01","2026-03-31"]

2. Al crear pedido, aplicar:
   INSPED con promoción_id incluido
   → Sistema calcula descuento automáticamente
```

---

### CU6: Gestión de Reseñas

#### Problema del Negocio
- ❌ No había recopilación formal de testimonios
- ❌ Opiniones no verificadas
- ❌ Sin control de contenido publicado

#### Solución Implementada

**Entidad:** `resenas`

```sql
CREATE TABLE resenas (
    resena_id SERIAL PRIMARY KEY,
    pedido_id INT REFERENCES pedidos(pedido_id) UNIQUE,  -- 1 reseña por pedido
    cliente_id INT REFERENCES usuarios(usuario_id),
    calificacion INT CHECK (calificacion >= 1 AND calificacion <= 5),
    comentario TEXT,
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    publicada BOOLEAN DEFAULT FALSE  -- Requiere aprobación
);
```

**Comandos:**
- `LISRES["*"]` → Ver reseñas publicadas (para mostrar públicamente)
- `INSRES["pedidoId","clienteId","calificacion","comentario"]` → Crear reseña
- `APRRES["resenaId"]` → Aprobar para publicación

**Flujo de trabajo:**
1. Cliente completa pedido
2. Sistema puede enviar correo solicitando reseña
3. Cliente envía: `INSRES["45","12","5","Excelente trabajo!"]`
4. Reseña queda pendiente de aprobación
5. Propietaria revisa: `APRRES["8"]`
6. Reseña publicada, visible en portafolio

**Beneficios:**
- ✅ **Control de calidad:** solo se publican reseñas apropiadas
- ✅ **Trazabilidad:** reseña ligada a pedido real
- ✅ **Marketing:** testimonios verificados
- ✅ **Mejora continua:** feedback estructurado

---

### CU7: Gestión de Pagos

#### Problema del Negocio
- ❌ Control manual de pagos (papel)
- ❌ Errores de cobro
- ❌ No se sabía quién pagó qué
- ❌ Difícil conciliar cuentas

#### Solución Implementada

**Entidad:** `pagos`

```sql
CREATE TABLE pagos (
    pago_id SERIAL PRIMARY KEY,
    pedido_id INT REFERENCES pedidos(pedido_id),
    monto DECIMAL(10,2),
    metodo_pago VARCHAR(50),  -- 'Efectivo', 'QR', 'Transferencia'
    fecha_pago TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    confirmado_por_id INT REFERENCES usuarios(usuario_id)  -- Quién lo recibió
);
```

**Comandos:**
- `LISPAG["pedidoId"]` → Ver pagos de un pedido
- `INSPAG["pedidoId","monto","metodoPago","confirmadoPorId"]` → Registrar pago

**Lógica de validación:**

```java
public Pago registrarPago(Long pedidoId, BigDecimal monto, 
                         String metodoPago, Long confirmadoPorId) {
    // 1. Calcular total del pedido
    BigDecimal totalFinal = pedido.calcularTotalFinal();
    
    // 2. Calcular ya pagado
    BigDecimal totalPagado = calcularTotalPagado(pedidoId);
    
    // 3. Calcular saldo pendiente
    BigDecimal saldoPendiente = totalFinal.subtract(totalPagado);
    
    // 4. Validar que no exceda
    if (monto.compareTo(saldoPendiente) > 0) {
        throw new IllegalArgumentException("El monto excede el saldo pendiente");
    }
    
    // 5. Registrar pago
    Pago pago = new Pago();
    pago.setPedido(pedido);
    pago.setMonto(monto);
    pago.setMetodoPago(metodoPago);
    pago.setConfirmadoPor(confirmadoPor);
    
    return pagoRepository.save(pago);
}
```

**Beneficios:**
- ✅ **Trazabilidad total:** cada pago registrado con fecha y responsable
- ✅ **Pagos parciales:** se pueden hacer abonos
- ✅ **Conciliación automática:** sistema calcula saldos
- ✅ **Reportes financieros:** ingresos por período
- ✅ **Auditoría:** se sabe quién confirmó cada pago

**Ejemplo:**
```
Pedido de Bs. 500:

1. Cliente da anticipo:
   INSPAG["45","250","Efectivo","1"]
   → Pagado: Bs. 250, Pendiente: Bs. 250

2. Cliente paga saldo:
   INSPAG["45","250","QR","1"]
   → Pagado: Bs. 500, Pendiente: Bs. 0

3. Ver historial:
   LISPAG["45"]
   → Lista ambos pagos con fechas y métodos
```

---

### CU8: Reportes y Estadísticas

#### Problema del Negocio
- ❌ No había manera de saber si se ganaba o perdía
- ❌ Decisiones basadas en intuición
- ❌ No se conocía rentabilidad real

#### Solución Implementada

**Comandos:**
- `REPREN["fechaInicio","fechaFin"]` → Reporte de rentabilidad
- `DASHB["*"]` → Dashboard de pedidos

**Servicio:** `ReporteService`

```java
public Map<String, Object> generarReporteRentabilidad(
        LocalDateTime fechaInicio, LocalDateTime fechaFin) {
    
    // 1. Obtener pedidos del período
    List<Pedido> pedidos = pedidoRepository
        .findByFechaEntregadoBetween(fechaInicio, fechaFin);
    
    // 2. Calcular ingresos (pagos recibidos)
    BigDecimal ingresos = pagoRepository
        .calcularIngresosPorPeriodo(fechaInicio, fechaFin);
    
    // 3. Calcular costos de materiales
    BigDecimal costos = pedidos.stream()
        .map(Pedido::getCostoMaterialesTotal)
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    
    // 4. Calcular margen
    BigDecimal margen = ingresos.subtract(costos);
    
    // 5. Retornar métricas
    Map<String, Object> reporte = new HashMap<>();
    reporte.put("cantidadPedidos", pedidos.size());
    reporte.put("ingresosTotales", ingresos);
    reporte.put("costosMaterialesTotales", costos);
    reporte.put("margenGanancia", margen);
    
    return reporte;
}
```

**Beneficios:**
- ✅ **Visibilidad financiera:** saber si el negocio es rentable
- ✅ **Decisiones basadas en datos:** qué servicios son más rentables
- ✅ **Control de costos:** detectar desviaciones
- ✅ **Planificación:** proyecciones basadas en históricos

**Ejemplo:**
```
Comando: REPREN["2025-10-01","2025-10-31"]

Respuesta:
=== Reporte de Rentabilidad ===
Período: 2025-10-01 a 2025-10-31
Cantidad de pedidos: 26
Ingresos totales: Bs. 14,300.00
Costos de materiales: Bs. 8,600.00
Margen de ganancia: Bs. 5,700.00 (39.9%)
```

---

## 4. Flujos de Negocio Automatizados

### Flujo 1: Pedido Completo (De principio a fin)

```
┌─────────────┐
│   CLIENTE   │
│  Solicita   │
│  servicio   │
└──────┬──────┘
       │
       ▼
┌─────────────────────────────────────────────────┐
│ 1. PROPIETARIA: Evalúa y crea pedido            │
│    INSPED["12","ARREGLO","Basta","50","2025-11-17"] │
│    → Sistema asigna ID #45                      │
│    → Estado: PENDIENTE_PRESUPUESTO              │
└──────┬──────────────────────────────────────────┘
       │
       ▼
┌─────────────────────────────────────────────────┐
│ 2. Cliente aprueba presupuesto                   │
│    ESTPED["45","APROBADO"]                      │
│    → Estado: APROBADO                           │
└──────┬──────────────────────────────────────────┘
       │
       ▼
┌─────────────────────────────────────────────────┐
│ 3. Se inicia trabajo                             │
│    ESTPED["45","EN_PROCESO"]                    │
│    → Puede asignar a ayudante                   │
└──────┬──────────────────────────────────────────┘
       │
       ▼
┌─────────────────────────────────────────────────┐
│ 4. Si necesita materiales                        │
│    SALIDA["8","45","0.5","1"]                   │
│    → Descuenta del inventario                   │
│    → Actualiza costo del pedido                 │
└──────┬──────────────────────────────────────────┘
       │
       ▼
┌─────────────────────────────────────────────────┐
│ 5. Trabajo terminado                             │
│    ESTPED["45","LISTO_ENTREGA"]                 │
│    → Sistema puede notificar al cliente        │
└──────┬──────────────────────────────────────────┘
       │
       ▼
┌─────────────────────────────────────────────────┐
│ 6. Cliente paga y recoge                         │
│    INSPAG["45","50","Efectivo","1"]             │
│    ESTPED["45","ENTREGADO"]                     │
│    → Pedido completado                          │
└──────┬──────────────────────────────────────────┘
       │
       ▼
┌─────────────────────────────────────────────────┐
│ 7. Cliente deja reseña (opcional)                │
│    INSRES["45","12","5","Excelente!"]           │
│    → Propietaria aprueba: APRRES["8"]           │
└─────────────────────────────────────────────────┘
```

### Flujo 2: Reabastecimiento de Inventario

```
┌─────────────────────────────────────────────────┐
│ 1. Sistema detecta stock bajo                    │
│    LISINV["*"]                                   │
│    → Tela algodón: 8m (alerta)                  │
└──────┬──────────────────────────────────────────┘
       │
       ▼
┌─────────────────────────────────────────────────┐
│ 2. Propietaria compra material                   │
│    → Compra 20m a Bs. 42/m                      │
└──────┬──────────────────────────────────────────┘
       │
       ▼
┌─────────────────────────────────────────────────┐
│ 3. Registra ingreso                              │
│    INGRES["8","20","42","1"]                    │
│    → Sistema calcula nuevo CPP                  │
│    → Stock: 8m + 20m = 28m                      │
│    → CPP actualizado                            │
└─────────────────────────────────────────────────┘
```

### Flujo 3: Generación de Reportes Mensuales

```
┌─────────────────────────────────────────────────┐
│ Último día del mes                               │
└──────┬──────────────────────────────────────────┘
       │
       ▼
┌─────────────────────────────────────────────────┐
│ Propietaria solicita reportes                    │
│ DASHB["*"]                                       │
│ → Estados de pedidos actuales                   │
└──────┬──────────────────────────────────────────┘
       │
       ▼
┌─────────────────────────────────────────────────┐
│ REPREN["2025-10-01","2025-10-31"]               │
│ → Rentabilidad del mes                          │
│ → Ingresos vs Costos                            │
│ → Margen de ganancia                            │
└──────┬──────────────────────────────────────────┘
       │
       ▼
┌─────────────────────────────────────────────────┐
│ Toma de decisiones                               │
│ - ¿Contratar más personal?                      │
│ - ¿Ajustar precios?                             │
│ - ¿Qué servicios promocionar?                   │
└─────────────────────────────────────────────────┘
```

---

## 5. Modelo de Datos

### Diagrama Entidad-Relación

```
              ┌───────────────┐
              │   usuarios    │ ◄─────┐
              ├───────────────┤       │
              │ usuario_id PK │       │
              │ nombre        │       │
              │ email         │       │
              │ rol           │       │
              └───┬───────────┘       │
                  │                   │
        ┌─────────┼──────────┐        │
        │         │          │        │
        ▼         ▼          ▼        │
┌───────────┐ ┌────────────┐ ┌──────┴─────────┐
│ pedidos   │ │  pagos     │ │ movimientos_   │
├───────────┤ ├────────────┤ │ inventario     │
│pedido_id│ │ │pago_id   │ │ │movimiento_id PK│
│cliente_id │ │ │pedido_id │ │ │item_id       FK│
│ayudante_id│ │ │monto       │ │ │pedido_id   FK│
│estado     │ │ │metodo_pago │ │ │tipo          │
│...        │ │ │confirm_por │ │ │cantidad      │
└─────┬─────┘ └──────┬─────┘ └──────┬─────────┘
      │              │               │
      │              │               ▼
      │              │       ┌───────────────┐
      │              │       │inventario_    │
      │              │       │items          │
      │              │       ├───────────────┤
      │              │       │item_id PK     │
      │              │       │nombre         │
      │              │       │stock_actual   │
      │              │       │costo_promedio │
      │              │       └───────────────┘
      │              │
      ├──────────────┼─────────┐
      ▼              ▼         ▼
┌───────────┐ ┌───────────┐ ┌───────────────┐
│ resenas   │ │promociones│ │ portafolio_   │
├───────────┤ ├───────────┤ │ items         │
│resena_id│ │ │promocion│ │ │portafolio_id  │
│pedido_id  │ │ │codigo     │ │ │pedido_id   FK│
│cliente_id │ │ │tipo_desc  │ │ │titulo        │
│calificac. │ │ │valor      │ │ │imagenes_url  │
└───────────┘ └───────────┘ └───────────────┘
```

### Integridad Referencial

El sistema garantiza:
- ✅ No se puede eliminar un cliente con pedidos activos
- ✅ No se puede eliminar un pedido con pagos registrados
- ✅ No se puede usar un item de inventario inexistente
- ✅ Las fechas son validadas (entrega no puede ser antes de solicitud)
- ✅ Los montos son validados (no negativos)

---

## 6. Integración y Comunicación

### Protocolo de Comunicación

```
CLIENTE                    SERVIDOR POP3                SISTEMA
   │                           │                           │
   │ 1. Envía email            │                           │
   │ ───────────────────────►  │                           │
   │                           │                           │
   │                           │ 2. Almacena en buzón      │
   │                           │                           │
   │                           │ ◄───────────────────────  │
   │                           │   3. Monitoreo cada 30s   │
   │                           │                           │
   │                           │   Conecta (USER/PASS)     │
   │                           │ ◄───────────────────────  │
   │                           │                           │
   │                           │   STAT (¿hay mensajes?)   │
   │                           │ ◄───────────────────────  │
   │                           │                           │
   │                           │   RETR 1 (leer mensaje 1) │
   │                           │ ◄───────────────────────  │
   │                           │                           │
   │                           │ ──────────────────────►   │
   │                           │   4. Parsea comando       │
   │                           │                           │
   │                           │   5. Ejecuta lógica       │
   │                           │      de negocio           │
   │                           │                           │
   │                           │   6. Genera respuesta     │
   │                           │                           │
   │                           │ ◄─────────────────────    │
   │                           │   DELE 1 (eliminar msg)   │
   │                           │                           │
   │                           │   QUIT                    │
   │                           │                           │
   │ 7. Envía respuesta        │ ◄─────────────────────    │
   │    vía SMTP               │   Conecta al SMTP         │
   │ ◄─────────────────────────│                           │
   │                                                       │
   │ 8. Recibe respuesta                                   │
   │    en bandeja de entrada                              │
```

### Formato de Comandos

**Estructura estándar:**
```
COMANDO["param1","param2","param3",...]
```

**Validaciones automáticas:**
- ✅ Comando reconocido
- ✅ Número correcto de parámetros
- ✅ Tipos de datos válidos
- ✅ Restricciones de negocio

**Ejemplo de error:**
```
Asunto: INSPED["1","ARREGLO"]

Respuesta:
Error: Parámetros insuficientes. 
Use: INSPED["clienteId","tipoServicio","descripcion","presupuesto","fechaEntrega"]
```

---

## 7. Seguridad y Control de Acceso

### Niveles de Acceso

| Operación | Propietario | Ayudante | Cliente | Sistema |
|-----------|:-----------:|:--------:|:-------:|:-------:|
| Crear usuarios | ✅ | ❌ | ❌ | ✅ |
| Ver todos los pedidos | ✅ | ✅ | ❌ | ✅ |
| Ver propios pedidos | ✅ | ✅ | ✅ | ✅ |
| Modificar inventario | ✅ | ✅ (salidas) | ❌ | ✅ |
| Aprobar reseñas | ✅ | ❌ | ❌ | ✅ |
| Ver reportes financieros | ✅ | ❌ | ❌ | ✅ |
| Registrar pagos | ✅ | ✅ | ❌ | ✅ |

### Autenticación

Actualmente el sistema valida:
- Email del remitente debe ser conocido
- Solo emails autorizados pueden ejecutar comandos sensibles

**Mejora futura:** Token de autenticación en asunto del correo

---

## 8. Reportes y Analytics

### Métricas Disponibles

#### Dashboard (`DASHB["*"]`)
- Pedidos por estado
- Distribución actual de trabajo
- Capacidad utilizada

#### Reporte de Rentabilidad (`REPREN["fechaInicio","fechaFin"]`)
- Ingresos del período
- Costos de materiales
- Margen de ganancia
- Cantidad de pedidos

### Exportación de Datos

Actualmente: Respuesta por correo en texto plano

**Mejora futura:**
- Exportar a Excel/CSV
- Gráficas visuales
- Dashboard web

---

## 9. Beneficios por Stakeholder

### Para la Propietaria (Soledad)
- ✅ **Control total desde cualquier lugar:** Solo necesita email
- ✅ **Visibilidad del negocio:** Sabe qué está pasando en tiempo real
- ✅ **Toma de decisiones informada:** Reportes automáticos
- ✅ **Menos errores:** Sistema valida todo
- ✅ **Escalabilidad:** Puede contratar más personal sin caos

### Para las Ayudantes
- ✅ **Claridad en tareas:** Saben qué pedidos les corresponden
- ✅ **Menos confusión:** Todo está registrado
- ✅ **Autonomía:** Pueden actualizar estados sin esperar a la propietaria
- ✅ **Control de inventario:** Saben qué materiales hay

### Para los Clientes
- ✅ **Transparencia:** Pueden consultar estado de su pedido
- ✅ **Confianza:** Sistema formal, no informal
- ✅ **Historial:** Pueden ver pedidos anteriores
- ✅ **Facilidad:** Solo necesitan enviar un correo

### Para el Negocio
- ✅ **Profesionalización:** Imagen de negocio serio
- ✅ **Escalabilidad:** Puede crecer sin colapsar
- ✅ **Métricas:** Sabe qué funciona y qué no
- ✅ **Eficiencia:** Ahorra tiempo en tareas administrativas

---

## 10. Roadmap y Evolución

### Versión Actual: 1.0 (Implementada)
- ✅ Comandos por correo electrónico
- ✅ 8 casos de uso completos
- ✅ 24 comandos disponibles
- ✅ Reportes automáticos
- ✅ Control de inventario
- ✅ Gestión de pagos

### Versión 1.1 (Próximos 3 meses)
- 🔄 Notificaciones automáticas (alertas de entrega)
- 🔄 Integración con QR de pago (BCB)
- 🔄 Dashboard web de solo lectura
- 🔄 Backup automático de BD

### Versión 2.0 (Próximos 6 meses)
- 🔜 App móvil (Android/iOS)
- 🔜 Catálogo de servicios online
- 🔜 Reserva de citas automática
- 🔜 Integración con redes sociales

### Versión 3.0 (Próximos 12 meses)
- 🔜 E-commerce completo
- 🔜 Múltiples sucursales
- 🔜 Programa de fidelización automatizado
- 🔜 BI y Machine Learning para predicciones

---

## Conclusión

El **Sistema de Gestión Integral para Confecciones Soledad** transforma un negocio informal en una empresa digitalizada y escalable. Cada componente del sistema resuelve un problema real del negocio, desde el control de pedidos hasta la toma de decisiones basada en datos.

**El sistema NO es solo tecnología, es una solución de negocio.**

---

**Documentado por:** Sistema AI Assistant  
**Fecha:** 14 de Noviembre, 2025  
**Versión:** 1.0  
**Contacto:** grupo07sa@tecnoweb.org.bo


