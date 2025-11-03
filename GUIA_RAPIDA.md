# Guía Rápida de Inicio

## Pasos para Ejecutar el Proyecto

### 1. Preparar la Base de Datos

```bash
# Conectarse a PostgreSQL
psql -h www.tecnoweb.org.bo -U grupo07sa -d db_grupo07sa

# Ejecutar el script de creación de tablas
\i database/schema.sql
```

### 2. Compilar y Ejecutar

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar la aplicación
mvn spring-boot:run
```

### 3. Verificar que el Sistema Funcione

Abrir un navegador y visitar:
```
http://localhost:8081/api/health
```

Deberías ver:
```json
{
  "status": "OK",
  "service": "Confecciones Soledad - Email Command System",
  "version": "1.0.0"
}
```

### 4. Probar un Comando sin Correo

```bash
curl -X POST "http://localhost:8081/api/test-command?subject=LISUSR[\"*\"]&senderEmail=test@ejemplo.com"
```

### 5. Enviar un Correo Real

Desde tu cliente de correo favorito (Gmail, Outlook, etc.):

```
Para: grupo07sa@tecnoweb.org.bo
Asunto: LISUSR["*"]
Cuerpo: (vacío)
```

Espera máximo 30 segundos y recibirás la respuesta.

---

## Comandos Más Usados

### Crear un Cliente
```
Asunto: INSUSR["María López","maria@example.com","CLIENTE","71234567"]
```

### Crear un Pedido
```
Asunto: INSPED["1","ARREGLO","Arreglo de pantalón","50.00","2025-01-20"]
```

### Ver Dashboard
```
Asunto: DASHB["*"]
```

### Ver Reporte de Rentabilidad
```
Asunto: REPREN["2025-01-01","2025-01-31"]
```

---

## Solución de Problemas Comunes

### Error de Conexión a Base de Datos

**Problema:**
```
Connection refused: connect
```

**Solución:**
- Verificar que las credenciales en `application.properties` sean correctas
- Verificar conectividad al servidor: `ping www.tecnoweb.org.bo`
- Verificar que el puerto 5432 esté abierto

### Error de Conexión a Correo

**Problema:**
```
Could not connect to mail server
```

**Solución:**
- Verificar credenciales de correo en `application.properties`
- Verificar que los puertos POP3 (110) y SMTP (25) estén abiertos
- Intentar desde otra red (puede estar bloqueado por firewall)

### Comando No Funciona

**Problema:**
El correo se envía pero no hay respuesta

**Solución:**
1. Verificar que el asunto del correo tenga el formato correcto
2. Esperar 30 segundos (intervalo de monitoreo)
3. Verificar los logs de la aplicación en consola
4. Forzar procesamiento manual: `curl -X POST http://localhost:8081/api/process-emails`

---

## Datos de Prueba Iniciales

Al ejecutar el script `schema.sql`, se crea automáticamente:

- **1 Usuario Propietario:**
  - Nombre: Soledad Propietaria
  - Email: soledad@confecciones.com
  - Rol: PROPIETARIO
  - Teléfono: 71234567

Puedes usar este usuario como base para las pruebas.

---

## Testing Rápido

```bash
# Ejecutar todos los tests
mvn test

# Ejecutar un test específico
mvn test -Dtest=UsuarioServiceTest

# Ver reporte de tests
mvn test
# Los resultados estarán en: target/surefire-reports/
```

---

## Configuración Personalizada

Si necesitas cambiar las credenciales o puertos, edita:

```
src/main/resources/application.properties
```

Principales configuraciones:

```properties
# Base de datos
spring.datasource.url=jdbc:postgresql://www.tecnoweb.org.bo:5432/db_grupo07sa
spring.datasource.username=grupo07sa
spring.datasource.password=grup007grup007*

# Correo POP3 (recibir)
mail.pop3.host=mail.tecnoweb.org.bo
mail.pop3.port=110
mail.pop3.username=grupo07sa@tecnoweb.org.bo
mail.pop3.password=grup007grup007*

# Correo SMTP (enviar)
spring.mail.host=mail.tecnoweb.org.bo
spring.mail.port=25
spring.mail.username=grupo07sa@tecnoweb.org.bo
spring.mail.password=grup007grup007*

# Puerto del servidor web
server.port=8081

# Intervalo de monitoreo (milisegundos)
email.monitoring.interval=30000
```

---

## Estructura Básica de un Comando

```
COMANDO["param1","param2","param3"]
     ↑       ↑        ↑        ↑
     |       |        |        |
  Nombre   Parámetros entre comillas, separados por comas
```

**Reglas:**
- COMANDO en MAYÚSCULAS
- Parámetros entre comillas dobles
- Separados por comas
- Sin espacios adicionales
- Todo en el asunto del correo

---

## Próximos Pasos

1. **Leer el README.md completo** para entender todos los comandos
2. **Ver EJEMPLOS.md** para casos de uso específicos
3. **Ejecutar los tests** para verificar que todo funcione
4. **Probar con correos reales** enviando comandos simples primero
5. **Explorar los endpoints REST** para debugging

---

## Contacto y Soporte

- **Email del sistema**: grupo07sa@tecnoweb.org.bo
- **Grupo**: 07
- **Materia**: Tecnología Web (INF513)
- **Universidad**: UAGRM

¡Listo para empezar! 🚀

