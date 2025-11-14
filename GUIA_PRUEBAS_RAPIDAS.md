# Guía de Pruebas Rápidas - Confecciones Soledad

## 🚀 Inicio Rápido: Prueba en 5 Minutos

### Paso 1: Verifica que el sistema esté corriendo

Abre el navegador y ve a:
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

---

### Paso 2: Prueba SIN enviar correos (Método Rápido)

Usa el endpoint de prueba para ver respuestas inmediatas:

#### Prueba 1: Comando HELP

**En tu navegador o Postman:**
```
POST http://localhost:8081/api/test-command?subject=HELP[*]
```

**Respuesta JSON:**
```json
{
  "comando": "HELP[*]",
  "remitente": "test@ejemplo.com",
  "respuesta": "=== Guía Rápida de Comandos ===\n\n(tabla completa de comandos)"
}
```

#### Prueba 2: Listar usuarios

```
POST http://localhost:8081/api/test-command?subject=LISUSR[*]
```

#### Prueba 3: Crear usuario de prueba

```
POST http://localhost:8081/api/test-command?subject=INSUSR["Test Usuario","test@test.com","CLIENTE","71111111"]
```

**Nota:** En el navegador, la URL codifica automáticamente las comillas.

---

### Paso 3: Prueba CON correos reales

#### 3.1 Escribe tu primer correo

**EN TU GMAIL (u otro correo):**

1. Nuevo correo
2. **Para:** `grupo07sa@tecnoweb.org.bo`
3. **Asunto:** Escribe tecla por tecla (NO copies):
   ```
   HELP[*]
   ```
   (Sin comillas por ahora, el sistema lo acepta)
4. **Cuerpo:** (opcional, puede estar vacío)
5. **Enviar**

#### 3.2 Espera la respuesta

- ⏱️ Máximo 30 segundos
- 📥 Revisa tu bandeja de entrada
- 📧 Busca correo de: `grupo07sa@tecnoweb.org.bo`
- 📝 Asunto será: `Re: HELP[*]`

#### 3.3 Si no llega

1. Revisa SPAM
2. Espera otro ciclo (30s más)
3. Revisa los logs del sistema (deberían mostrar que procesó tu correo)

---

## 📋 Secuencia de Pruebas Completa

### Test Suite: Casos de Uso Básicos

Ejecuta estos comandos EN ORDEN para probar todo el sistema:

```
# Test 1: Ayuda general
HELP[*]

# Test 2: Listar usuarios iniciales
LISUSR[*]

# Test 3: Crear un cliente de prueba
INSUSR["Maria Lopez","maria.test@gmail.com","CLIENTE","71234567"]

# Test 4: Verificar que se creó (debería aparecer en la lista)
LISUSR[*]

# Test 5: Buscar el usuario recién creado (asume ID 2)
BUSUSR["2"]

# Test 6: Crear un pedido para ese cliente
INSPED["2","ARREGLO","Basta de pantalon","50.00","2025-11-20"]

# Test 7: Listar pedidos (debería aparecer el nuevo)
LISPED[*]

# Test 8: Aprobar el pedido (asume ID 1)
ESTPED["1","APROBADO"]

# Test 9: Iniciar trabajo
ESTPED["1","EN_PROCESO"]

# Test 10: Ver inventario actual
LISINV[*]

# Test 11: Crear un ítem de inventario (si está vacío)
INSINV["Hilo Negro","CONO","10"]

# Test 12: Registrar ingreso de material
INGRES["1","5","8.50","1"]

# Test 13: Registrar uso en el pedido
SALIDA["1","1","0.2","1"]

# Test 14: Marcar como listo
ESTPED["1","LISTO_ENTREGA"]

# Test 15: Registrar pago
INSPAG["1","50.00","Efectivo","1"]

# Test 16: Marcar como entregado
ESTPED["1","ENTREGADO"]

# Test 17: Crear una reseña
INSRES["1","2","5","Excelente servicio"]

# Test 18: Listar reseñas (estará pendiente de aprobación)
LISRES[*]

# Test 19: Aprobar la reseña (asume ID 1)
APRRES["1"]

# Test 20: Crear una promoción
INSPRO["PROMO15","Descuento prueba","PORCENTAJE","15","2025-11-01","2025-12-31"]

# Test 21: Listar promociones
LISPRO[*]

# Test 22: Dashboard general
DASHB[*]

# Test 23: Reporte de rentabilidad del mes
REPREN["2025-11-01","2025-11-30"]

# Test 24: Ver pagos del pedido
LISPAG["1"]

# Test 25: Agregar al portafolio
INSPOR["Arreglo de prueba","Descripcion test","http://img.com/1.jpg","http://img.com/2.jpg","http://img.com/3.jpg"]

# Test 26: Listar portafolio
LISPOR[*]
```

---

## 📊 Checklist de Comandos Testeados

Marca cada comando que pruebes:

### CU1: Gestión de Usuarios
- [ ] HELP[*]
- [ ] LISUSR[*]
- [ ] INSUSR[...datos...]
- [ ] UPDUSR[...datos...]
- [ ] DELUSR["id"]
- [ ] BUSUSR["id"]

### CU3: Gestión de Pedidos
- [ ] LISPED[*]
- [ ] INSPED[...datos...]
- [ ] ESTPED["id","estado"]
- [ ] BUSPED["id"]

### CU4: Gestión de Inventario
- [ ] LISINV[*]
- [ ] INSINV[...datos...]
- [ ] INGRES[...datos...]
- [ ] SALIDA[...datos...]

### CU5: Gestión de Promociones
- [ ] LISPRO[*]
- [ ] INSPRO[...datos...]

### CU6: Gestión de Reseñas
- [ ] LISRES[*]
- [ ] INSRES[...datos...]
- [ ] APRRES["id"]

### CU7: Gestión de Pagos
- [ ] LISPAG["pedidoId"]
- [ ] INSPAG[...datos...]

### CU2: Gestión de Portafolio
- [ ] LISPOR[*]
- [ ] INSPOR[...datos...]

### CU8: Reportes
- [ ] DASHB[*]
- [ ] REPREN["fecha1","fecha2"]

---

## 🔥 Comandos Simples para Copiar (SIN comillas en parámetro simple)

Estos comandos puedes copiarlos DIRECTAMENTE al asunto del correo:

```
HELP[*]
LISUSR[*]
LISPED[*]
LISINV[*]
LISPRO[*]
LISRES[*]
LISPOR[*]
DASHB[*]
```

**Estos NO necesitan comillas** porque el sistema acepta `*` sin comillas.

---

## 🎯 Comandos con Parámetros Múltiples

Para estos, **DEBES escribirlos directamente** (no copies):

### Crear Usuario (Más común)
```
Escribe tecla por tecla en el asunto:
I N S U S R [ " J u a n   L o p e z " , " j u a n @ g m a i l . c o m " , " C L I E N T E " , " 7 1 2 3 4 5 6 7 " ]

Resultado: INSUSR["Juan Lopez","juan@gmail.com","CLIENTE","71234567"]
```

### Crear Pedido
```
INSPED["2","ARREGLO","Basta de pantalon","50.00","2025-11-20"]
```

**Parámetros:**
1. ID del cliente (del LISUSR)
2. Tipo: ARREGLO o CONFECCION
3. Descripción (sin acentos)
4. Monto (con punto decimal)
5. Fecha (formato: YYYY-MM-DD)

### Registrar Pago
```
INSPAG["1","50.00","Efectivo","1"]
```

**Parámetros:**
1. ID del pedido
2. Monto pagado
3. Método: Efectivo, QR, Transferencia, etc
4. ID de quien confirma (tu ID de usuario)

---

## 🧪 Script de Prueba Completo (CURL)

Si tienes `curl` instalado, puedes ejecutar este script para probar todo:

```bash
#!/bin/bash
# Pruebas del sistema Confecciones Soledad

BASE_URL="http://localhost:8081/api/test-command"

echo "=== Test 1: HELP ==="
curl -X POST "$BASE_URL?subject=HELP[*]"

echo -e "\n\n=== Test 2: Listar Usuarios ==="
curl -X POST "$BASE_URL?subject=LISUSR[*]"

echo -e "\n\n=== Test 3: Crear Usuario ==="
curl -X POST "$BASE_URL?subject=INSUSR[\"TestUser\",\"test@test.com\",\"CLIENTE\",\"71111111\"]"

echo -e "\n\n=== Test 4: Listar Pedidos ==="
curl -X POST "$BASE_URL?subject=LISPED[*]"

echo -e "\n\n=== Test 5: Dashboard ==="
curl -X POST "$BASE_URL?subject=DASHB[*]"

echo -e "\n\n=== Test 6: Inventario ==="
curl -X POST "$BASE_URL?subject=LISINV[*]"

echo -e "\n\n✅ Pruebas completadas"
```

**Guarda como:** `test-sistema.sh` y ejecuta:
```bash
bash test-sistema.sh
```

---

## 🐛 Debugging: ¿Qué hago si algo falla?

### Ver logs del sistema

Los logs te dirán exactamente qué pasó:

```
2025-11-14T08:54:15.919 INFO  Procesando email de: tu@email.com con asunto: HELP["*"]
2025-11-14T08:54:15.919 INFO  Procesando comando: HELP["*"]
2025-11-14T08:54:16.227 INFO  Conectado al servidor SMTP
2025-11-14T08:54:20.036 INFO  Correo enviado exitosamente a: tu@email.com
```

**Si ves:** `Error: Formato de comando inválido`
→ Problema con las comillas

**Si ves:** `Error: Parámetros insuficientes`
→ Faltan parámetros en el comando

**Si ves:** `Error: Usuario no encontrado`
→ El ID que pusiste no existe

---

## 📞 Comandos de Emergencia

### ¿Sistema no responde?

**Forzar procesamiento manual:**
```bash
curl -X POST http://localhost:8081/api/process-emails
```

Esto hace que el sistema procese todos los correos INMEDIATAMENTE sin esperar el ciclo de 30s.

### ¿Quieres ver todos los comandos disponibles?

```bash
curl http://localhost:8081/api/commands
```

Devuelve JSON con todos los comandos.

---

## ✅ Resultado Esperado de Cada Prueba

### HELP[*]
```
=== Guía Rápida de Comandos ===

Formato general: COMANDO["param1","param2",...]
Ejemplo: INSPED["1","ARREGLO","Basta de pantalón","150.00","2025-11-30"]
Puedes filtrar con HELP["CU7"] o HELP["INSPAG"].

CU    | Comando  | Sintaxis                                      | Descripción
-------------------------------------------------------------------------------------------
CU1   | LISUSR   | LISUSR["*"]                                   | Listar todos los usuarios
CU1   | INSUSR   | INSUSR["nombre","email","rol","telefono"]     | Crear usuario...
(más comandos...)
```

### LISUSR[*]
```
=== Listado de Usuarios ===

ID: 1 | Nombre: Soledad Propietaria | Email: soledad@confecciones.com | Rol: PROPIETARIO | Teléfono: 71234567
```

### INSUSR[...]
```
Éxito: Usuario creado correctamente.
```

### LISPED[*]
```
=== Listado de Pedidos ===

ID: 1 | Cliente: Maria Lopez | Tipo: ARREGLO | Estado: APROBADO | Presupuesto: Bs. 50.00
```

### DASHB[*]
```
=== Dashboard ===

Pedidos Pendientes: 5
Pedidos Aprobados: 2
Pedidos En Proceso: 12
Pedidos Listos para Entrega: 4
Pedidos Entregados: 145
Pedidos Cancelados: 8
```

---

## 🎓 Ejemplo de Sesión de Prueba Completa

### Escenario: Probar flujo completo de un pedido

**Tiempo estimado:** 10 minutos  
**Requisito:** Email personal (Gmail, Outlook, etc)

#### 1. Prepara la base de datos

Primero verifica qué usuarios existen:

```
Asunto: LISUSR[*]
```

Anota el ID de un usuario CLIENTE (o créalo si no hay).

#### 2. Crea un pedido de prueba

```
Asunto: INSPED["2","ARREGLO","Prueba de sistema","100.00","2025-11-25"]
```

Anota el ID del pedido que te devuelve (ejemplo: ID: 5).

#### 3. Sigue el ciclo de vida

```
# Ver el pedido
Asunto: BUSPED["5"]

# Aprobar
Asunto: ESTPED["5","APROBADO"]

# Iniciar trabajo
Asunto: ESTPED["5","EN_PROCESO"]

# Marcar listo
Asunto: ESTPED["5","LISTO_ENTREGA"]

# Registrar pago
Asunto: INSPAG["5","100.00","Efectivo","1"]

# Entregar
Asunto: ESTPED["5","ENTREGADO"]
```

#### 4. Verifica con Dashboard

```
Asunto: DASHB[*]
```

Deberías ver que aumentó el contador de "Pedidos Entregados".

#### 5. Crea una reseña

```
Asunto: INSRES["5","2","5","Prueba exitosa del sistema"]
```

#### 6. Aprueba la reseña

```
Asunto: APRRES["1"]
```

#### 7. Genera reporte

```
Asunto: REPREN["2025-11-01","2025-11-30"]
```

---

## 🎯 Tips para NO Fallar

### ✅ HAZLO ASÍ:

1. **Abre Gmail en tu navegador**
2. **Nuevo correo**
3. **Para:** `grupo07sa@tecnoweb.org.bo`
4. **Asunto:** Escribe con tu teclado:
   - Escribe: `HELP`
   - Presiona: `[` (corchete izquierdo)
   - Presiona: `Shift + 2` = `"` (comilla)
   - Escribe: `*`
   - Presiona: `Shift + 2` = `"` (comilla)
   - Presiona: `]` (corchete derecho)
   - **Resultado:** `HELP["*"]`
5. **Enviar**
6. **Espera 30 segundos**
7. **Revisa tu bandeja**

### ❌ NO HAGAS ESTO:

1. ❌ NO copies comandos desde Word
2. ❌ NO copies desde PDFs
3. ❌ NO uses comillas del corrector del celular
4. ❌ NO uses acentos en parámetros (á, é, í)
5. ❌ NO olvides el `@tecnoweb.org.bo`

---

## 🔍 Verificación de Correo Antes de Enviar

Antes de enviar, verifica visualmente:

```
✅ CORRECTO: HELP["*"]
❌ MALO:     HELP["*"]  (comillas curvas)
❌ MALO:     HELP[*]    (sin comillas, pero puede funcionar para *)
❌ MALO:     HELP (*)   (paréntesis en lugar de corchetes)
❌ MALO:     help["*"]  (minúsculas funcionan, pero mejor mayúsculas)
```

---

## 📝 Template de Correo Perfecto

```
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📧 NUEVO CORREO

Para: grupo07sa@tecnoweb.org.bo

Asunto: LISUSR["*"]

Cuerpo: (vacío o cualquier texto)

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
```

**Presiona ENVIAR**  
**Espera 30 segundos**  
**Revisa tu bandeja de entrada**  

---

## 🎉 Si Todo Funciona Correctamente

Recibirás respuestas como estas:

```
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
De: grupo07sa@tecnoweb.org.bo
Para: tu@email.com
Asunto: Re: LISUSR["*"]

=== Listado de Usuarios ===

ID: 1 | Nombre: Soledad Propietaria | Email: soledad@confecciones.com | Rol: PROPIETARIO | Teléfono: 71234567
ID: 2 | Nombre: Maria Lopez | Email: maria@gmail.com | Rol: CLIENTE | Teléfono: 72345678

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
```

---

## 💡 Pro Tips

### Tip 1: Usa HELP frecuentemente
```
HELP["CU7"]  → Solo comandos de pagos
HELP["INSPAG"] → Solo sintaxis de INSPAG
```

### Tip 2: Guarda tus comandos frecuentes
Crea un archivo de texto con tus comandos más usados:
```
LISUSR[*]
LISPED[*]
DASHB[*]
```

Cópialos desde ahí cuando los necesites (si usas editor de texto plano).

### Tip 3: Usa el endpoint REST para pruebas rápidas
```bash
# Más rápido que enviar correos
curl -X POST "http://localhost:8081/api/test-command?subject=LISUSR[*]"
```

### Tip 4: Manten un log personal
Anota los IDs que vas creando:
```
Usuario "Juan": ID 5
Pedido "Vestido María": ID 12
Inventario "Hilo Azul": ID 3
```

---

## 📱 Desde el Celular

### Gmail en Android/iOS

1. Abre la app de Gmail
2. Toca el botón de nuevo correo (+)
3. **Para:** `grupo07sa@tecnoweb.org.bo`
4. **Asunto:** Toca el campo y escribe:
   - Toca `H` `E` `L` `P`
   - Toca el símbolo `[`
   - **IMPORTANTE:** Desactiva el autocorrector si cambia las comillas
   - Toca `Shift` + `2` para comillas rectas
   - Toca `*`
   - Toca `Shift` + `2` nuevamente
   - Toca `]`
5. Enviar

---

## 🏆 Caso de Éxito

### Usuario reporta:

> "Envié HELP[*] y en 15 segundos recibí una tabla completa con todos los comandos. 
> Luego probé LISUSR[*] y vi mi usuario. 
> Creé un pedido con INSPED y funcionó perfecto. 
> ¡El sistema es genial!"

### Tu turno:

1. Envía `HELP[*]`
2. Espera 30 segundos
3. Si no llega, envía `HELP[*]` de nuevo escribiéndolo tecla por tecla
4. Si sigue sin llegar, verifica que el sistema esté corriendo

---

**Última actualización:** 14 de Noviembre, 2025  
**Versión del sistema:** 1.0  
**Soporte:** grupo07sa@tecnoweb.org.bo


