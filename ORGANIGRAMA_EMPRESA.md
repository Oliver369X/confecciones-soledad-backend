# Organigrama - Confecciones Soledad

## Estructura Organizacional del Negocio

```
                    ┌─────────────────────────────┐
                    │      PROPIETARIA            │
                    │   (Soledad - Owner)         │
                    │  - Gestión General          │
                    │  - Decisiones Estratégicas  │
                    │  - Relaciones Clientes VIP  │
                    └─────────────┬───────────────┘
                                  │
                    ┌─────────────┴───────────────┐
                    │                             │
          ┌─────────▼────────┐        ┌──────────▼─────────┐
          │   AYUDANTES      │        │  SISTEMA DIGITAL   │
          │  (Empleadas)     │        │  (Automatización)  │
          │  - Costura       │        │  - Email Commands  │
          │  - Acabados      │        │  - Inventario      │
          │  - Atención      │        │  - Reportes        │
          └────────┬─────────┘        └──────────┬─────────┘
                   │                             │
                   │                             │
          ┌────────▼─────────┐        ┌─────────▼──────────┐
          │    CLIENTES      │        │    BASE DE DATOS    │
          │  - Frecuentes    │◄───────┤  - Pedidos          │
          │  - Ocasionales   │        │  - Pagos            │
          │  - Corporativos  │        │  - Inventario       │
          └──────────────────┘        └─────────────────────┘
```

---

## Roles y Responsabilidades

### 1. Propietaria (PROPIETARIO)
**Persona:** Soledad  
**Nivel de acceso:** Total

**Responsabilidades:**
- ✅ Supervisión general del negocio
- ✅ Aprobación de presupuestos importantes
- ✅ Gestión de relaciones con clientes VIP
- ✅ Decisiones estratégicas y de inversión
- ✅ Aprobación de promociones
- ✅ Gestión de reseñas y reputación
- ✅ Revisión de reportes de rentabilidad
- ✅ Compra de materiales e insumos
- ✅ Control de inventario

**Acceso al sistema:**
- Todos los comandos disponibles
- Reportes financieros completos
- Gestión de usuarios
- Aprobación de reseñas

---

### 2. Ayudantes (AYUDANTE)
**Personas:** Empleadas de costura y atención  
**Nivel de acceso:** Operativo

**Responsabilidades:**
- ✅ Ejecución de pedidos de confección
- ✅ Ejecución de arreglos
- ✅ Atención directa a clientes
- ✅ Registro de avances en pedidos
- ✅ Control de materiales usados
- ✅ Confirmación de pagos recibidos
- ✅ Actualización de estados de pedidos

**Acceso al sistema:**
- Consultar pedidos asignados
- Actualizar estados de trabajo
- Registrar salidas de inventario
- Confirmar pagos
- Ver información de clientes

---

### 3. Clientes (CLIENTE)
**Personas:** Usuarios del servicio  
**Nivel de acceso:** Cliente

**Tipos de clientes:**

#### 3.1 Clientes Frecuentes
- Conocen el servicio y calidad
- Pedidos recurrentes
- Elegibles para promociones especiales

#### 3.2 Clientes Ocasionales
- Usuarios esporádicos
- Necesidades puntuales
- Potencial de conversión a frecuentes

#### 3.3 Clientes Corporativos
- Empresas u organizaciones
- Pedidos en volumen
- Contratos especiales

**Capacidades:**
- Solicitar presupuestos
- Realizar pedidos
- Consultar estado de sus pedidos
- Realizar pagos
- Dejar reseñas
- Ver portafolio

---

## Flujo de Trabajo por Rol

### Flujo Propietaria
```
1. Recibe solicitud de cliente (correo/presencial)
2. Evalúa el trabajo y genera presupuesto
3. Crea pedido en el sistema → INSPED
4. Asigna ayudante (si aplica)
5. Registra ingreso de materiales → INGRES
6. Supervisa avance → BUSPED
7. Confirma pagos → INSPAG
8. Revisa reportes → REPREN, DASHB
9. Aprueba reseñas → APRRES
10. Actualiza portafolio → INSPOR
```

### Flujo Ayudante
```
1. Consulta pedidos asignados → LISPED
2. Verifica materiales disponibles → LISINV
3. Registra uso de materiales → SALIDA
4. Actualiza estado del pedido → ESTPED
5. Confirma pago al cliente → INSPAG
6. Notifica finalización a propietaria
```

### Flujo Cliente
```
1. Solicita servicio (arreglo o confección)
2. Recibe presupuesto
3. Aprueba presupuesto → Pedido creado
4. Sistema le notifica avances por correo
5. Realiza pagos (parciales o total)
6. Recibe prenda terminada
7. Deja reseña → INSRES
```

---

## Casos de Uso por Rol

| Caso de Uso | Propietaria | Ayudante | Cliente | Sistema |
|-------------|:-----------:|:--------:|:-------:|:-------:|
| **CU1: Gestión de Usuarios** | ✅ Total | ❌ | ❌ | ✅ |
| **CU2: Gestión de Portafolio** | ✅ Total | 👁️ Consulta | 👁️ Consulta | ✅ |
| **CU3: Gestión de Pedidos** | ✅ Total | ✅ Asignados | 👁️ Propios | ✅ |
| **CU4: Gestión de Inventario** | ✅ Total | ✅ Salidas | ❌ | ✅ |
| **CU5: Gestión de Promociones** | ✅ Total | 👁️ Consulta | 👁️ Consulta | ✅ |
| **CU6: Gestión de Reseñas** | ✅ Aprobar | 👁️ Consulta | ✅ Crear | ✅ |
| **CU7: Gestión de Pagos** | ✅ Total | ✅ Confirmar | ✅ Pagar | ✅ |
| **CU8: Reportes y Analytics** | ✅ Total | 👁️ Básicos | ❌ | ✅ |

**Leyenda:**
- ✅ = Acceso completo
- 👁️ = Solo consulta
- ❌ = Sin acceso

---

## Dimensionamiento del Personal

### Tamaño Actual
- **1 Propietaria** (Soledad)
- **1-3 Ayudantes** (según demanda)
- **Base de clientes:** Variable (5-30 pedidos activos)

### Proyección de Crecimiento
Con el sistema implementado, se puede manejar:
- **Hasta 50 pedidos simultáneos** sin saturación
- **Control de inventario automático** reduce errores
- **Reportes en tiempo real** mejoran toma de decisiones
- **Portafolio digital** atrae más clientes

---

## Comunicación Interna

### Canales Oficiales
1. **Sistema de comandos por correo** (principal)
   - Propietaria: `grupo07sa@tecnoweb.org.bo`
   - Automatizado 24/7

2. **Presencial** (taller)
   - Coordinación diaria
   - Entrega de pedidos

3. **Teléfono/WhatsApp** (urgencias)
   - Consultas rápidas
   - Confirmaciones

---

## Beneficios del Organigrama Digital

### Para la Propietaria
- ✅ Control total desde cualquier lugar
- ✅ Visibilidad de todo el negocio
- ✅ Reportes financieros automáticos
- ✅ Trazabilidad de cada pedido

### Para las Ayudantes
- ✅ Claridad en tareas asignadas
- ✅ Menos errores en inventario
- ✅ Confirmación rápida de pagos

### Para los Clientes
- ✅ Transparencia en el proceso
- ✅ Seguimiento de sus pedidos
- ✅ Historial de servicios
- ✅ Facilidad de comunicación

---

## Próximos Pasos de Expansión

Si el negocio crece, se podría:
1. **Contratar más ayudantes** → El sistema ya soporta múltiples usuarios
2. **Abrir sucursal** → Cada local puede tener su inventario separado
3. **Especializar roles** → Ayudantes específicas por tipo de servicio
4. **Implementar e-commerce** → Venta de prendas confeccionadas
5. **Marketing digital** → Campañas basadas en reportes del sistema

---

**Fecha de creación:** 14 de Noviembre, 2025  
**Sistema:** Confecciones Soledad - Gestión Integral v1.0  
**Contacto:** grupo07sa@tecnoweb.org.bo


