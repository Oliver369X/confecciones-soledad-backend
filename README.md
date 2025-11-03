# Sistema Integral de Gestión - Confecciones Soledad

## Descripción

Sistema integral de gestión para "Confecciones Soledad" que permite administrar pedidos de arreglo y confección, clientes, inventario, pagos y más, mediante comandos enviados por correo electrónico.

Este sistema implementa los 8 casos de uso definidos en el proyecto, permitiendo la gestión completa del negocio a través de una interfaz de comandos por email.

## Características Principales

### ✅ Casos de Uso Implementados

1. **CU1 - Gestión de Usuarios**: Administrar propietaria, ayudantes y clientes
2. **CU2 - Gestión de Portafolio**: Galería de trabajos realizados
3. **CU3 - Gestión de Pedidos**: Ciclo de vida completo de pedidos
4. **CU4 - Gestión de Inventarios**: Control de stock y costos de insumos
5. **CU5 - Gestión de Promociones**: Descuentos y ofertas
6. **CU6 - Gestión de Reseñas**: Opiniones de clientes
7. **CU7 - Gestión de Pagos**: Registro de pagos parciales y totales
8. **CU8 - Reportes y Estadísticas**: Rentabilidad y dashboard

### 🔧 Tecnologías Utilizadas

- **Backend**: Java 17, Spring Boot 3.2.0
- **Base de Datos**: PostgreSQL
- **ORM**: Spring Data JPA / Hibernate
- **Correo**: JavaMail (POP3 para recibir, SMTP para enviar)
- **Testing**: JUnit 5, Spring Boot Test
- **Build**: Maven

## Configuración del Sistema

### Credenciales del Servidor

- **Servidor**: www.tecnoweb.org.bo
- **Usuario**: grupo07sa
- **Email del Sistema**: grupo07sa@tecnoweb.org.bo
- **Base de Datos**: db_grupo07sa

### Prerequisitos

- Java 17 o superior
- Maven 3.6 o superior
- Acceso a la base de datos PostgreSQL en tecnoweb.org.bo
- Acceso al servidor de correo mail.tecnoweb.org.bo

## Instalación y Ejecución

### 1. Clonar o Descargar el Proyecto

```bash
cd confecciones-soledad-backend
```

### 2. Configurar la Base de Datos

Ejecutar el script SQL ubicado en `database/schema.sql` en PostgreSQL:

```bash
psql -h www.tecnoweb.org.bo -U grupo07sa -d db_grupo07sa -f database/schema.sql
```

### 3. Configurar el Archivo application.properties

El archivo `src/main/resources/application.properties` ya está configurado con las credenciales del grupo. Ajustar si es necesario.

### 4. Compilar el Proyecto

```bash
mvn clean compile
```

### 5. Ejecutar Tests (Opcional)

```bash
mvn test
```

### 6. Ejecutar la Aplicación

```bash
mvn spring-boot:run
```

La aplicación iniciará en el puerto 8081 y comenzará a monitorear correos automáticamente cada 30 segundos.

## Uso del Sistema

### Formato de Comandos

Todos los comandos deben enviarse en el **asunto del correo** siguiendo este formato:

```
COMANDO["parametro1","parametro2",...]
```

### Comandos Disponibles

#### CU1: Gestión de Usuarios

```
LISUSR["*"]                                           - Listar todos los usuarios
INSUSR["nombre","email","rol","telefono"]            - Insertar usuario
UPDUSR["id","nombre","email","rol","telefono"]       - Actualizar usuario
DELUSR["id"]                                         - Eliminar usuario
BUSUSR["id"]                                         - Buscar usuario
```

**Roles válidos**: PROPIETARIO, AYUDANTE, CLIENTE

#### CU3: Gestión de Pedidos

```
LISPED["*"]                                                              - Listar todos los pedidos
INSPED["clienteId","tipoServicio","descripcion","presupuesto","fecha"]  - Insertar pedido
ESTPED["pedidoId","nuevoEstado"]                                        - Actualizar estado
BUSPED["id"]                                                             - Buscar pedido
```

**Tipos de servicio**: ARREGLO, CONFECCION  
**Estados**: PENDIENTE_PRESUPUESTO, APROBADO, EN_PROCESO, LISTO_ENTREGA, ENTREGADO, CANCELADO  
**Formato de fecha**: yyyy-MM-dd (ejemplo: 2025-01-15)

#### CU4: Gestión de Inventario

```
LISINV["*"]                                         - Listar inventario
INSINV["nombre","unidadMedida","stockInicial"]     - Crear ítem
INGRES["itemId","cantidad","costoUnit","usuarioId"] - Registrar ingreso
SALIDA["itemId","pedidoId","cantidad","usuarioId"]  - Registrar salida
```

#### CU5: Gestión de Promociones

```
LISPRO["*"]                                                           - Listar promociones
INSPRO["codigo","descripcion","tipo","valor","fechaIni","fechaFin"]  - Crear promoción
```

**Tipos de descuento**: PORCENTAJE, MONTO_FIJO

#### CU6: Gestión de Reseñas

```
LISRES["*"]                                        - Listar reseñas publicadas
INSRES["pedidoId","clienteId","calif","comentario"] - Crear reseña
APRRES["resenaId"]                                 - Aprobar reseña
```

**Calificación**: Entre 1 y 5

#### CU7: Gestión de Pagos

```
LISPAG["pedidoId"]                                      - Listar pagos de un pedido
INSPAG["pedidoId","monto","metodoPago","confirmadoPor"] - Registrar pago
```

#### CU2: Gestión de Portafolio

```
LISPOR["*"]                                                       - Listar portafolio
INSPOR["titulo","descripcion","imgPrinc","imgAntes","imgDespues"] - Crear ítem
```

#### CU8: Reportes y Estadísticas

```
REPREN["fechaInicio","fechaFin"]  - Reporte de rentabilidad
DASHB["*"]                         - Dashboard de pedidos
```

## Ejemplos de Uso

### Ejemplo 1: Crear un Usuario

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: INSUSR["María López","maria@example.com","CLIENTE","71234567"]
```

**Respuesta esperada:**
```
De: grupo07sa@tecnoweb.org.bo
Asunto: Re: INSUSR[...]

Éxito: Usuario creado correctamente.
```

### Ejemplo 2: Crear un Pedido

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: INSPED["1","ARREGLO","Arreglo de pantalón jean","50.00","2025-01-15"]
```

**Respuesta esperada:**
```
De: grupo07sa@tecnoweb.org.bo
Asunto: Re: INSPED[...]

Éxito: Pedido creado correctamente. ID: 5
```

### Ejemplo 3: Reporte de Rentabilidad

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: REPREN["2025-01-01","2025-01-31"]
```

**Respuesta esperada:**
```
=== Reporte de Rentabilidad ===

Período: 2025-01-01 a 2025-01-31
Cantidad de pedidos: 15
Ingresos totales: Bs. 2,500.00
Costos de materiales: Bs. 800.00
Margen de ganancia: Bs. 1,700.00
```

## Endpoints REST (Testing Manual)

Para pruebas sin correo, el sistema incluye endpoints REST:

### Verificar Estado del Sistema
```bash
curl http://localhost:8081/api/health
```

### Listar Comandos Disponibles
```bash
curl http://localhost:8081/api/commands
```

### Probar un Comando Manualmente
```bash
curl -X POST "http://localhost:8081/api/test-command?subject=LISUSR[\"*\"]&senderEmail=test@ejemplo.com"
```

### Procesar Correos Manualmente
```bash
curl -X POST http://localhost:8081/api/process-emails
```

## Estructura del Proyecto

```
confecciones-soledad-backend/
├── src/
│   ├── main/
│   │   ├── java/com/confecciones/soledad/
│   │   │   ├── controller/          # Controladores REST
│   │   │   ├── email/                # Clientes POP3 y SMTP
│   │   │   ├── model/                # Entidades JPA
│   │   │   ├── repository/           # Repositorios JPA
│   │   │   ├── service/              # Lógica de negocio
│   │   │   └── ConfeccionesSoledadApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       ├── java/com/confecciones/soledad/service/
│       └── resources/application-test.properties
├── database/
│   └── schema.sql
├── pom.xml
└── README.md
```

## Base de Datos

### Tablas Implementadas

1. **usuarios** - Gestión de usuarios del sistema
2. **promociones** - Descuentos y ofertas
3. **pedidos** - Pedidos de arreglo y confección
4. **inventario_items** - Ítems de inventario
5. **movimientos_inventario** - Ingresos y salidas de inventario
6. **pagos** - Registro de pagos
7. **resenas** - Reseñas de clientes
8. **portafolio_items** - Galería de trabajos

Ver `database/schema.sql` para el esquema completo.

## Testing

El proyecto incluye tests unitarios para los servicios principales:

- `UsuarioServiceTest`: Tests de gestión de usuarios
- `PedidoServiceTest`: Tests de gestión de pedidos
- `InventarioServiceTest`: Tests de inventario
- `CommandProcessorTest`: Tests del procesador de comandos

Ejecutar tests:
```bash
mvn test
```

## Manejo de Errores

El sistema maneja varios tipos de errores:

- **Comandos malformados**: Responde con el formato esperado
- **Parámetros insuficientes**: Indica qué parámetros faltan
- **Errores de base de datos**: Reporta el problema específico
- **Errores de validación**: Mensajes claros sobre qué validación falló

Todos los errores se responden por correo electrónico al remitente.

## Logging

El sistema genera logs detallados:

- Nivel INFO para operaciones normales
- Nivel DEBUG para detalles de procesamiento
- Nivel ERROR para problemas y excepciones

Los logs se muestran en consola durante la ejecución.

## Autores

- Grupo 07 - Tecnología Web (INF513)
- Oliver Barrido Diego Torrez
- Universidad Autónoma Gabriel René Moreno

## Licencia

Proyecto académico - Universidad Autónoma Gabriel René Moreno

## Soporte

Para problemas o consultas, enviar un correo a: grupo07sa@tecnoweb.org.bo

