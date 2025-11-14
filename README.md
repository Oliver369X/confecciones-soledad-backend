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

### Ayuda detallada de comandos (documentación viva)
```bash
curl http://localhost:8081/api/help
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

# Arquitectura del Sistema

- **Capa de Entrada**
- **Correo**: POP3 para leer asuntos como comandos; SMTP para enviar respuestas.
- **REST (testing manual)**: Endpoints en `EmailTestController` bajo `/api`.
- **Capa de Aplicación (Servicios)**
- `EmailMonitoringService`: Monitorea correos cada `email.monitoring.interval` ms y procesa cada mensaje.
- `CommandProcessor`: Parsea el asunto y enruta a los servicios de dominio.
- **Capa de Dominio**
- Servicios: `UsuarioService`, `PedidoService`, `InventarioService`, `PromocionService`, `PagoService`, `ResenaService`, `PortafolioService`, `ReporteService`.
- Entidades JPA: `Usuario`, `Pedido`, `InventarioItem`, `MovimientoInventario`, `Promocion`, `Pago`, `Resena`, `PortafolioItem`.
- Repositorios Spring Data JPA para persistencia en PostgreSQL.
- **Infraestructura**
- `ClientPOP` (POP3) y `ClientSMTP` (SMTP) basados en Jakarta Mail/Spring Mail.
- Configuración en `application.properties` y sobrescribible por variables de entorno.

Diagrama lógico (texto):

Usuario -> Email (Asunto=Comando) -> POP3 (ClientPOP) -> EmailMonitoringService -> CommandProcessor -> Servicios/Repositorios -> PostgreSQL
                                                                                         |-> SMTP (ClientSMTP) -> Respuesta por correo

# Flujo de Procesamiento de Emails

- **Monitoreo**: `@Scheduled` en `EmailMonitoringService.monitorEmails()` con `fixedDelay` configurable.
- **Lectura**: `ClientPOP.getUnreadEmails()` obtiene asunto y remitente de cada mensaje de INBOX.
- **Parsing**: `CommandProcessor` valida formato `COMANDO["param1",...]` y extrae parámetros.
- **Ejecución**: Switch por comando invoca el servicio correspondiente.
- **Respuesta**: `ClientSMTP.sendReply(to, subject, body)` envía el resultado al remitente.
- **Limpieza**: Si se envía respuesta OK, se marca el mensaje para eliminación con `ClientPOP.deleteMessage(n)`.

# Configuración por Variables de Entorno

Las propiedades pueden sobrescribirse con variables de entorno (estándar Spring Boot). Equivalencias comunes:

- Base de datos
  - `SPRING_DATASOURCE_URL`
  - `SPRING_DATASOURCE_USERNAME`
  - `SPRING_DATASOURCE_PASSWORD`
- POP3
  - `MAIL_POP3_HOST`
  - `MAIL_POP3_PORT`
  - `MAIL_POP3_USERNAME`
  - `MAIL_POP3_PASSWORD`
- SMTP
  - `SPRING_MAIL_HOST`
  - `SPRING_MAIL_PORT`
  - `SPRING_MAIL_USERNAME`
  - `SPRING_MAIL_PASSWORD`
- App
  - `SERVER_PORT` (por defecto 8081)
  - `EMAIL_MONITORING_INTERVAL` (ms, por defecto 30000)

Sugerencia: evitar hardcodear credenciales en `application.properties` y usar variables de entorno en despliegues.

# Perfiles y Ejecución Local

- **Perfil por defecto**: Usa PostgreSQL remoto y servidores de correo configurados en `application.properties`.
- **Tests**: Incluye dependencias H2 para pruebas. Puedes crear `src/test/resources/application-test.properties` y ejecutar con `-Dspring.profiles.active=test` si se requiere un perfil aislado.

Ejemplos:

```bash
# Ejecutar con variables de entorno
SERVER_PORT=8081 EMAIL_MONITORING_INTERVAL=45000 \
SPRING_DATASOURCE_URL="jdbc:postgresql://host:5432/db" \
SPRING_DATASOURCE_USERNAME="user" SPRING_DATASOURCE_PASSWORD="pass" \
mvn spring-boot:run
```

# Build y Despliegue

- **Compilar**: `mvn clean package`
- **Ejecutar JAR**:

```bash
java -jar target/confecciones-soledad-backend-1.0.0.jar \
  --server.port=8081 \
  --email.monitoring.interval=30000 \
  --spring.datasource.url=jdbc:postgresql://host:5432/db \
  --spring.datasource.username=user \
  --spring.datasource.password=pass \
  --spring.mail.host=mail.host --spring.mail.port=25 \
  --spring.mail.username=user@host --spring.mail.password=pass
```

# Troubleshooting

- **No llegan respuestas por correo**
  - Verificar `spring.mail.*` y conectividad a SMTP.
  - Revisar logs `org.springframework.mail=DEBUG`.
- **No se leen correos**
  - Verificar `mail.pop3.*` y que INBOX tenga mensajes.
  - Confirmar que no requiera TLS (`starttls` está deshabilitado por defecto).
- **Errores de comando**
  - Asegurar formato exacto del asunto y comillas dobles.
  - Revisar parámetros obligatorios por comando.
- **Conexión a BD**
  - Validar URL, usuario y password de PostgreSQL y accesibilidad de red.

# Seguridad

- No commitear credenciales reales en repositorios públicos.
- Usar variables de entorno/secret managers en despliegues.
- Validar y sanear entrada: el sistema parsea comandos desde el asunto; evitar ejecutar comandos de remitentes no autorizados si se requiere restricción (p. ej. whitelists a nivel de `EmailMonitoringService`).
- Limitar logs sensibles (ocultar passwords/hosts si se publican logs).

# Limitaciones y Próximos Pasos

- No hay autenticación/autorización por remitente; se puede añadir lista blanca o tokens en el asunto.
- No hay Dockerfile ni orquestación; puede añadirse contenedor y CI/CD.
- No hay validaciones profundas de dominio (p. ej. formato de teléfono, rangos de montos) en todos los comandos; se pueden fortalecer.
- Añadir perfiles separados (dev/test/prod) y `application-*.properties` dedicados.
- Documentar colección Postman para los endpoints REST de testing.

# Docker y Orquestación

- **Prerequisitos**: Docker 24+, Docker Compose v2.
- **Archivos**: `Dockerfile`, `docker-compose.yml`, `.env.example`.

## Variables de entorno

Puedes copiar `.env.example` a `.env` y ajustar valores:

```bash
cp .env.example .env
```

Variables clave:

- App: `SERVER_PORT`, `EMAIL_MONITORING_INTERVAL`
- DB: `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`
- Mail: `SPRING_MAIL_HOST`, `SPRING_MAIL_PORT`, `SPRING_MAIL_USERNAME`, `SPRING_MAIL_PASSWORD`

## Levantar con Compose

```bash
docker compose build
docker compose up -d

# Verificar
curl http://localhost:${SERVER_PORT:-8081}/api/health
curl http://localhost:${SERVER_PORT:-8081}/api/help
```

## Parar

```bash
docker compose down
```

## Notas

- El servicio `app` espera que `postgres` esté saludable antes de iniciar.
- En producción, usa secretos/variables de entorno en lugar de credenciales en texto plano.
