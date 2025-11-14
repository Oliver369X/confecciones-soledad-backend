# Ejemplos de Uso - Sistema Confecciones Soledad

## ⚠️ IMPORTANTE: Formato de Comandos

### Reglas Básicas

1. **Todos los comandos deben enviarse a:** `grupo07sa@tecnoweb.org.bo`
2. **Los comandos van en el ASUNTO del correo** (no en el cuerpo)
3. **Formato:** `COMANDO["param1","param2","param3"]`
4. **Usar comillas rectas** `"` NO comillas curvas `"` o `"`

### ✅ CORRECTO:
```
Asunto: LISUSR["*"]
Asunto: INSUSR["Juan Perez","juan@example.com","CLIENTE","71234567"]
Asunto: HELP["*"]
```

### ❌ INCORRECTO:
```
Asunto: LISUSR["*"]  ← Comillas curvas
Asunto: LISUSR[*]    ← Sin comillas
Asunto: LISUSR *     ← Sin corchetes
```

### 💡 Tip: Cómo escribir correctamente

**Si copias y pegas desde Word/Google Docs:**
- Las comillas pueden convertirse automáticamente a comillas curvas
- **Solución:** Escribe el comando directamente en tu cliente de correo
- O copia desde este archivo en modo texto plano

**Comillas correctas en tu teclado:**
- Windows: `Shift + 2` → `"`
- Mac: `Shift + '` → `"`

---

## 🎯 Comandos Listos para Copiar (COPY-PASTE SEGURO)

Estos comandos tienen comillas RECTAS y puedes copiarlos directamente:

### Comandos Simples (Listar Todo)

```
HELP[*]
```

```
LISUSR[*]
```

```
LISPED[*]
```

```
LISINV[*]
```

```
LISPRO[*]
```

```
LISRES[*]
```

```
LISPOR[*]
```

```
DASHB[*]
```

### Comandos de Creación (Ajusta los IDs según tu caso)

**Crear Usuario Cliente:**
```
INSUSR["Maria Lopez","maria@gmail.com","CLIENTE","71234567"]
```

**Crear Pedido de Arreglo:**
```
INSPED["1","ARREGLO","Basta de pantalon","50.00","2025-11-20"]
```

**Actualizar Estado de Pedido:**
```
ESTPED["1","APROBADO"]
```

**Registrar Pago:**
```
INSPAG["1","50.00","Efectivo","1"]
```

**Buscar Usuario:**
```
BUSUSR["1"]
```

**Buscar Pedido:**
```
BUSPED["1"]
```

**Reporte Mensual:**
```
REPREN["2025-11-01","2025-11-30"]
```

---

## Comando HELP - Tu Mejor Amigo

### ¿Olvidaste cómo usar un comando?

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: HELP["*"]
```

**⚠️ ESCRIBE DIRECTAMENTE (no copies):**
- Abre tu cliente de correo (Gmail, Outlook, etc)
- En el campo "Para": escribe `grupo07sa@tecnoweb.org.bo`
- En el campo "Asunto": escribe exactamente: `HELP["*"]`
- Usa la tecla de comillas de tu teclado (Shift + 2)
- Presiona Enviar

**Recibirás en máximo 30 segundos:**
- ✅ Lista completa de todos los comandos
- ✅ Sintaxis de cada comando
- ✅ Descripción de parámetros
- ✅ Organizado por Caso de Uso

**También puedes filtrar:**
```
Asunto: HELP["CU1"]    ← Solo comandos de Gestión de Usuarios
Asunto: HELP["CU7"]    ← Solo comandos de Gestión de Pagos
Asunto: HELP["LISUSR"] ← Solo el comando LISUSR
```

---

## 🔧 Solución de Problemas Comunes

### Problema 1: "Error: Formato de comando inválido"

**Causas posibles:**
1. ❌ Estás usando comillas curvas: `"texto"` en lugar de `"texto"`
2. ❌ Falta un corchete: `LISUSR["*"` en lugar de `LISUSR["*"]`
3. ❌ Copiaste desde Word/PDF y las comillas se convirtieron

**Solución:**
1. ✅ Abre un nuevo correo
2. ✅ Escribe el comando DIRECTAMENTE (no copies)
3. ✅ Usa tu teclado para escribir las comillas: Shift + 2 = `"`
4. ✅ Verifica que los corchetes estén bien: `[` y `]`

**Ejemplo paso a paso:**
```
1. Abre Gmail
2. Nuevo correo
3. Para: grupo07sa@tecnoweb.org.bo
4. Asunto: (escribe tecla por tecla)
   L I S U S R [ Shift+2 * Shift+2 ]
   Resultado: LISUSR["*"]
5. Enviar
```

### Problema 2: "No recibo respuesta"

**Solución:**
1. ✅ Espera 30 segundos (el sistema revisa cada 30s)
2. ✅ Revisa tu bandeja de entrada
3. ✅ Revisa tu carpeta de SPAM
4. ✅ La respuesta viene de: `grupo07sa@tecnoweb.org.bo`
5. ✅ El asunto será: `Re: TU_COMANDO`

### Problema 3: HELP no funciona

**Verifica:**
1. ✅ Asunto exacto: `HELP["*"]` (con comillas rectas)
2. ✅ Sin espacios extra antes o después
3. ✅ Corchetes correctos: `[` y `]` (no paréntesis)

**Prueba este texto copiando CARACTER POR CARACTER:**
```
HELP["*"]
```

Si sigues teniendo problemas, escribe:
```
Asunto: HELP[*]
```
(Sin comillas, el sistema ahora lo acepta)

---

## CU1: Gestión de Usuarios

### 1.1 Listar Todos los Usuarios

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: LISUSR["*"]
```

**Respuesta esperada:**
```
=== Listado de Usuarios ===

ID: 1 | Nombre: Soledad Propietaria | Email: soledad@confecciones.com | Rol: PROPIETARIO | Teléfono: 71234567
ID: 2 | Nombre: María López | Email: maria@example.com | Rol: CLIENTE | Teléfono: 72345678
```

### 1.2 Insertar un Usuario

**✅ COPIA ESTE COMANDO (tiene comillas rectas):**

```
INSUSR["Juan Perez","juan@example.com","AYUDANTE","73456789"]
```

**Instrucciones:**
1. Selecciona el texto de arriba
2. Copia (Ctrl+C)
3. Abre tu correo
4. Pega en el campo "Asunto" (Ctrl+V)
5. Verifica visualmente que las comillas sean rectas `"`
6. Para: `grupo07sa@tecnoweb.org.bo`
7. Enviar

**Roles válidos:** PROPIETARIO, AYUDANTE, CLIENTE

**Respuesta esperada:**
```
Éxito: Usuario creado correctamente.
```

**Si recibes error:**
- Las comillas se convirtieron al pegar
- Solución: Escribe el comando manualmente tecla por tecla

### 1.3 Buscar un Usuario

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: BUSUSR["1"]
```

**Respuesta esperada:**
```
Usuario encontrado:
ID: 1
Nombre: Soledad Propietaria
Email: soledad@confecciones.com
Rol: PROPIETARIO
Teléfono: 71234567
```

---

## CU3: Gestión de Pedidos

### 3.1 Listar Todos los Pedidos

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: LISPED["*"]
```

**Respuesta esperada:**
```
=== Listado de Pedidos ===

ID: 1 | Cliente: María López | Tipo: ARREGLO | Estado: APROBADO | Presupuesto: Bs. 50.00
ID: 2 | Cliente: Juan Pérez | Tipo: CONFECCION | Estado: EN_PROCESO | Presupuesto: Bs. 200.00
```

### 3.2 Crear un Pedido de Arreglo

**✅ COPIA ESTE COMANDO:**

```
INSPED["1","ARREGLO","Arreglo de dobladillo en pantalon jean","50.00","2025-11-20"]
```

**Parámetros:**
- `"1"` = ID del cliente (usa el ID que viste en LISUSR)
- `"ARREGLO"` = Tipo de servicio
- `"Arreglo de..."` = Descripción (sin acentos)
- `"50.00"` = Precio en bolivianos
- `"2025-11-20"` = Fecha de entrega (formato: YYYY-MM-DD)

**Respuesta esperada:**
```
Éxito: Pedido creado correctamente. ID: 1
```

### 3.3 Crear un Pedido de Confección

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: INSPED["2","CONFECCION","Confección de vestido de fiesta en tela satinada","350.00","2025-02-10"]
```

**Respuesta esperada:**
```
Éxito: Pedido creado correctamente. ID: 6
```

### 3.4 Actualizar Estado de Pedido

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: ESTPED["5","APROBADO"]
```

**Respuesta esperada:**
```
Éxito: Estado del pedido actualizado correctamente.
```

### 3.5 Buscar un Pedido

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: BUSPED["5"]
```

**Respuesta esperada:**
```
Pedido encontrado:
ID: 5
Cliente: María López
Tipo: ARREGLO
Estado: APROBADO
Descripción: Arreglo de dobladillo en pantalón jean
Presupuesto: Bs. 50.00
Costo materiales: Bs. 5.00
```

---

## CU4: Gestión de Inventario

### 4.1 Listar Inventario

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: LISINV["*"]
```

**Respuesta esperada:**
```
=== Inventario ===

ID: 1 | Nombre: Hilo Blanco | Stock: 250.00 metros | Costo promedio: Bs. 0.50
ID: 2 | Nombre: Cierre 20cm | Stock: 100.00 unidades | Costo promedio: Bs. 2.50
```

### 4.2 Crear Ítem de Inventario

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: INSINV["Tela Algodón Azul","metros","0"]
```

**Respuesta esperada:**
```
Éxito: Ítem de inventario creado correctamente.
```

### 4.3 Registrar Ingreso (Compra)

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: INGRES["1","100","0.45","1"]
```

Donde:
- Item ID: 1 (Hilo Blanco)
- Cantidad: 100 metros
- Costo unitario: Bs. 0.45
- Usuario ID: 1

**Respuesta esperada:**
```
Éxito: Ingreso de inventario registrado correctamente.
```

### 4.4 Registrar Salida (Uso en Pedido)

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: SALIDA["1","5","10","1"]
```

Donde:
- Item ID: 1 (Hilo Blanco)
- Pedido ID: 5
- Cantidad: 10 metros
- Usuario ID: 1

**Respuesta esperada:**
```
Éxito: Salida de inventario registrada correctamente.
```

---

## CU5: Gestión de Promociones

### 5.1 Listar Promociones

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: LISPRO["*"]
```

**Respuesta esperada:**
```
=== Promociones ===

ID: 1 | Código: VERANO2025 | Tipo: PORCENTAJE | Valor: 15.00 | Vigencia: 2025-01-01 a 2025-03-31 | Activa: Sí
```

### 5.2 Crear Promoción por Porcentaje

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: INSPRO["INVIERNO20","Descuento de invierno","PORCENTAJE","20.00","2025-06-01","2025-08-31"]
```

**Respuesta esperada:**
```
Éxito: Promoción creada correctamente.
```

### 5.3 Crear Promoción por Monto Fijo

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: INSPRO["NUEVOCLIENTE","Descuento para nuevos clientes","MONTO_FIJO","25.00","2025-01-01","2025-12-31"]
```

**Respuesta esperada:**
```
Éxito: Promoción creada correctamente.
```

---

## CU6: Gestión de Reseñas

### 6.1 Listar Reseñas Publicadas

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: LISRES["*"]
```

**Respuesta esperada:**
```
=== Reseñas Publicadas ===

ID: 1 | Pedido: 3 | Cliente: María López | Calificación: 5/5 | Comentario: Excelente trabajo, muy rápido
ID: 2 | Pedido: 4 | Cliente: Juan Pérez | Calificación: 4/5 | Comentario: Buen servicio
```

### 6.2 Crear Reseña

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: INSRES["5","2","5","Excelente atención y trabajo de calidad"]
```

Donde:
- Pedido ID: 5
- Cliente ID: 2
- Calificación: 5
- Comentario: "Excelente atención y trabajo de calidad"

**Respuesta esperada:**
```
Éxito: Reseña creada correctamente. Esperando aprobación.
```

### 6.3 Aprobar Reseña

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: APRRES["3"]
```

**Respuesta esperada:**
```
Éxito: Reseña aprobada y publicada.
```

---

## CU7: Gestión de Pagos

### 7.1 Listar Pagos de un Pedido

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: LISPAG["5"]
```

**Respuesta esperada:**
```
=== Pagos del Pedido ===

ID: 1 | Monto: Bs. 25.00 | Método: Efectivo | Fecha: 2025-01-10 10:30:00
ID: 2 | Monto: Bs. 25.00 | Método: QR | Fecha: 2025-01-15 14:20:00

Total pagado: Bs. 50.00
```

### 7.2 Registrar Pago

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: INSPAG["6","150.00","Efectivo","1"]
```

Donde:
- Pedido ID: 6
- Monto: Bs. 150.00
- Método de pago: Efectivo
- Confirmado por (Usuario ID): 1

**Respuesta esperada:**
```
Éxito: Pago registrado correctamente.
```

---

## CU2: Gestión de Portafolio

### 2.1 Listar Portafolio

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: LISPOR["*"]
```

**Respuesta esperada:**
```
=== Portafolio ===

ID: 1 | Título: Arreglo de vestido de novia | Descripción: Ajuste completo de vestido
ID: 2 | Título: Confección de traje | Descripción: Traje a medida completo
```

### 2.2 Crear Ítem de Portafolio

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: INSPOR["Arreglo de pantalón jean","Dobladillo y ajuste de cintura","http://example.com/img1.jpg","http://example.com/antes.jpg","http://example.com/despues.jpg"]
```

**Respuesta esperada:**
```
Éxito: Ítem de portafolio creado correctamente.
```

---

## CU8: Reportes y Estadísticas

### 8.1 Reporte de Rentabilidad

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

### 8.2 Dashboard de Pedidos

**Correo a enviar:**
```
Para: grupo07sa@tecnoweb.org.bo
Asunto: DASHB["*"]
```

**Respuesta esperada:**
```
=== Dashboard ===

Pedidos Pendientes: 5
Pedidos Aprobados: 3
Pedidos En Proceso: 7
Pedidos Listos para Entrega: 2
Pedidos Entregados: 48
Pedidos Cancelados: 1
```

---

## Ejemplos de Errores Comunes

### Error: Comando Malformado

**Correo enviado:**
```
Asunto: LISUSR *
```

**Respuesta:**
```
Error: Formato de comando inválido. Use: COMANDO["parametros"]
```

### Error: Parámetros Insuficientes

**Correo enviado:**
```
Asunto: INSUSR["Solo Un Parámetro"]
```

**Respuesta:**
```
Error: Parámetros insuficientes. Use: INSUSR["nombre","email","rol","telefono"]
```

### Error: Comando No Reconocido

**Correo enviado:**
```
Asunto: OBTENER["*"]
```

**Respuesta:**
```
Error: Comando no reconocido. Comandos disponibles: LISUSR, INSUSR, LISPED, INSPED, ...
```

---

## Notas Importantes

1. **Formato Estricto**: Los comandos deben seguir exactamente el formato especificado
2. **Comillas**: Los parámetros deben estar entre comillas dobles
3. **Separadores**: Los parámetros se separan con comas
4. **Fechas**: Usar formato ISO (yyyy-MM-dd)
5. **Decimales**: Usar punto como separador decimal (ejemplo: 50.00)
6. **Respuesta Automática**: El sistema responde automáticamente al remitente
7. **Tiempo de Respuesta**: Las respuestas se envían dentro de 30 segundos

