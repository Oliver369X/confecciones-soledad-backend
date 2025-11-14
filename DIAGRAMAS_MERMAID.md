# Diagramas del Sistema - Confecciones Soledad

Este archivo contiene todos los diagramas profesionales del sistema en formato Mermaid. Puedes visualizarlos en:
- https://www.mermaidchart.com/
- GitHub (soporta Mermaid nativamente)
- Editores como VS Code con extensión Mermaid

---

## 1. Arquitectura del Sistema

```mermaid
graph TB
    subgraph "USUARIO"
        U1[Cliente Gmail]
        U2[Propietaria]
        U3[Ayudante]
    end
    
    subgraph "CAPA DE COMUNICACIÓN"
        POP3[Servidor POP3<br/>mail.tecnoweb.org.bo:110]
        SMTP[Servidor SMTP<br/>mail.tecnoweb.org.bo:25]
    end
    
    subgraph "APLICACIÓN SPRING BOOT"
        MON[EmailMonitoringService<br/>@Scheduled cada 30s]
        CP[CommandProcessor<br/>Parser & Router]
        CPOP[ClientPOP<br/>Socket Manual]
        CSMTP[ClientSMTP<br/>Socket Manual]
        
        subgraph "SERVICIOS DE NEGOCIO"
            US[UsuarioService]
            PS[PedidoService]
            IS[InventarioService]
            PGS[PagoService]
            PRS[PromocionService]
            RS[ResenaService]
            POS[PortafolioService]
            REPS[ReporteService]
        end
    end
    
    subgraph "PERSISTENCIA"
        JPA[Spring Data JPA<br/>Hibernate]
        DB[(PostgreSQL<br/>db_grupo07sa)]
    end
    
    U1 -->|Envía correo| POP3
    U2 -->|Envía comando| POP3
    U3 -->|Envía comando| POP3
    
    MON -->|Conecta cada 30s| CPOP
    CPOP -->|Lee correos| POP3
    CPOP -->|Retorna EmailData| MON
    
    MON -->|Procesa comando| CP
    CP -->|Enruta a| US
    CP -->|Enruta a| PS
    CP -->|Enruta a| IS
    CP -->|Enruta a| PGS
    CP -->|Enruta a| PRS
    CP -->|Enruta a| RS
    CP -->|Enruta a| POS
    CP -->|Enruta a| REPS
    
    US --> JPA
    PS --> JPA
    IS --> JPA
    PGS --> JPA
    PRS --> JPA
    RS --> JPA
    POS --> JPA
    REPS --> JPA
    
    JPA --> DB
    
    CP -->|Genera respuesta| MON
    MON -->|Envía respuesta| CSMTP
    CSMTP -->|Envía correo| SMTP
    SMTP -->|Entrega a| U1
    SMTP -->|Entrega a| U2
    SMTP -->|Entrega a| U3
    
    style MON fill:#fff2cc
    style CP fill:#fff2cc
    style CPOP fill:#dae8fc
    style CSMTP fill:#dae8fc
    style DB fill:#f8cecc
    style POP3 fill:#d5e8d4
    style SMTP fill:#d5e8d4
```

---

## 2. Modelo de Base de Datos (Entidad-Relación)

```mermaid
erDiagram
    USUARIOS ||--o{ PEDIDOS : "cliente"
    USUARIOS ||--o{ PEDIDOS : "ayudante_asignado"
    USUARIOS ||--o{ PAGOS : "confirmado_por"
    USUARIOS ||--o{ RESENAS : "escribe"
    USUARIOS ||--o{ MOVIMIENTOS_INVENTARIO : "registra"
    
    PEDIDOS ||--o{ PAGOS : "tiene"
    PEDIDOS ||--o{ RESENAS : "recibe"
    PEDIDOS ||--o{ MOVIMIENTOS_INVENTARIO : "consume"
    PEDIDOS }o--|| PROMOCIONES : "aplica"
    PEDIDOS ||--o| PORTAFOLIO_ITEMS : "muestra_en"
    
    INVENTARIO_ITEMS ||--o{ MOVIMIENTOS_INVENTARIO : "movimiento_de"
    
    USUARIOS {
        int usuario_id PK
        string nombre_completo
        string email UK
        string password_hash
        enum rol "PROPIETARIO, AYUDANTE, CLIENTE"
        string telefono
        timestamp fecha_registro
    }
    
    PEDIDOS {
        int pedido_id PK
        int cliente_id FK
        int ayudante_id FK "nullable"
        enum tipo_servicio "ARREGLO, CONFECCION"
        text descripcion_prenda
        enum estado "PENDIENTE_PRESUPUESTO, APROBADO, EN_PROCESO, LISTO_ENTREGA, ENTREGADO, CANCELADO"
        timestamp fecha_solicitud
        date fecha_entrega_estimada
        timestamp fecha_entregado "nullable"
        decimal presupuesto_total
        decimal costo_materiales_total
        int promocion_id FK "nullable"
        decimal monto_descuento
    }
    
    INVENTARIO_ITEMS {
        int item_id PK
        string nombre
        decimal stock_actual
        string unidad_medida
        decimal costo_promedio_ponderado
    }
    
    MOVIMIENTOS_INVENTARIO {
        int movimiento_id PK
        int item_id FK
        int pedido_id FK "nullable para INGRESO"
        enum tipo "INGRESO, SALIDA_PEDIDO, AJUSTE"
        decimal cantidad
        decimal costo_unitario_ingreso "solo INGRESO"
        timestamp fecha
        int usuario_id FK
    }
    
    PAGOS {
        int pago_id PK
        int pedido_id FK
        decimal monto
        string metodo_pago "Efectivo, QR, etc"
        timestamp fecha_pago
        int confirmado_por_id FK
    }
    
    PROMOCIONES {
        int promocion_id PK
        string codigo UK
        text descripcion
        enum tipo_descuento "PORCENTAJE, MONTO_FIJO"
        decimal valor_descuento
        date fecha_inicio
        date fecha_fin
        boolean activa
    }
    
    RESENAS {
        int resena_id PK
        int pedido_id FK UK
        int cliente_id FK
        int calificacion "1..5"
        text comentario
        timestamp fecha
        boolean publicada "default false"
    }
    
    PORTAFOLIO_ITEMS {
        int portafolio_id PK
        int pedido_id FK "nullable"
        string titulo
        text descripcion
        string imagen_url_principal
        string imagen_url_antes
        string imagen_url_despues
        boolean publicado
    }
```

---

## 3. Flujo Completo de Procesamiento de Correo

```mermaid
sequenceDiagram
    participant C as Cliente
    participant POP as Servidor POP3
    participant MON as EmailMonitoringService
    participant POP_CLI as ClientPOP
    participant CP as CommandProcessor
    participant SERV as Servicio de Negocio
    participant DB as PostgreSQL
    participant SMTP_CLI as ClientSMTP
    participant SMTP as Servidor SMTP
    
    Note over MON: @Scheduled cada 30 segundos
    
    C->>POP: Envía correo con comando<br/>INSPED["1","ARREGLO",...]
    
    activate MON
    MON->>POP_CLI: getUnreadEmails()
    activate POP_CLI
    
    POP_CLI->>POP: Conectar (Socket)
    POP-->>POP_CLI: +OK Dovecot ready
    
    POP_CLI->>POP: USER grupo07sa
    POP-->>POP_CLI: +OK
    
    POP_CLI->>POP: PASS grup007grup007*
    POP-->>POP_CLI: +OK Login successful
    
    POP_CLI->>POP: STAT
    POP-->>POP_CLI: +OK 1 mensaje
    
    POP_CLI->>POP: RETR 1
    POP-->>POP_CLI: Contenido del email
    
    POP_CLI->>POP_CLI: parseEmail(content)
    Note right of POP_CLI: Extrae:<br/>- From: cliente@gmail.com<br/>- Subject: INSPED[...]
    
    POP_CLI-->>MON: List<EmailData>
    deactivate POP_CLI
    
    loop Para cada email
        MON->>CP: processCommand(subject)
        activate CP
        
        CP->>CP: Validar formato<br/>COMANDO["param1",...]
        
        CP->>CP: Extraer comando y parámetros
        
        alt Comando: INSPED
            CP->>SERV: crearPedido(params)
            activate SERV
            
            SERV->>SERV: Validar cliente existe
            SERV->>SERV: Validar fecha >= hoy
            SERV->>SERV: Crear objeto Pedido
            
            SERV->>DB: save(pedido)
            activate DB
            DB-->>SERV: Pedido ID: 45
            deactivate DB
            
            SERV-->>CP: "Éxito: Pedido creado. ID: 45"
            deactivate SERV
        end
        
        CP-->>MON: Respuesta generada
        deactivate CP
        
        MON->>SMTP_CLI: sendReply(cliente, subject, response)
        activate SMTP_CLI
        
        SMTP_CLI->>SMTP: Conectar (Socket puerto 25)
        SMTP-->>SMTP_CLI: 220 ESMTP ready
        
        SMTP_CLI->>SMTP: HELO mail.tecnoweb.org.bo
        SMTP-->>SMTP_CLI: 250 OK
        
        SMTP_CLI->>SMTP: MAIL FROM: <grupo07sa@tecnoweb.org.bo>
        SMTP-->>SMTP_CLI: 250 Sender ok
        
        SMTP_CLI->>SMTP: RCPT TO: <cliente@gmail.com>
        SMTP-->>SMTP_CLI: 250 Recipient ok
        
        SMTP_CLI->>SMTP: DATA
        SMTP-->>SMTP_CLI: 354 End with .
        
        SMTP_CLI->>SMTP: From: grupo07sa@...<br/>To: cliente@...<br/>Subject: Re: INSPED[...]<br/>Body: Éxito: Pedido creado. ID: 45<br/>.
        SMTP-->>SMTP_CLI: 250 Message accepted
        
        SMTP_CLI->>SMTP: QUIT
        SMTP-->>SMTP_CLI: 221 Closing
        
        SMTP_CLI-->>MON: true (enviado)
        deactivate SMTP_CLI
        
        MON->>POP_CLI: deleteMessage(1)
        activate POP_CLI
        POP_CLI->>POP: DELE 1
        POP-->>POP_CLI: +OK
        POP_CLI->>POP: QUIT
        deactivate POP_CLI
    end
    
    SMTP->>C: Entrega respuesta
    
    deactivate MON
    
    Note over C: Cliente recibe:<br/>"Éxito: Pedido creado. ID: 45"
```

---

## 4. Máquina de Estados - Ciclo de Vida del Pedido

```mermaid
stateDiagram-v2
    [*] --> PENDIENTE_PRESUPUESTO: Cliente solicita servicio<br/>INSPED[...]
    
    PENDIENTE_PRESUPUESTO --> APROBADO: Cliente aprueba<br/>presupuesto<br/>ESTPED[id,"APROBADO"]
    PENDIENTE_PRESUPUESTO --> CANCELADO: Cliente rechaza o<br/>no responde
    
    APROBADO --> EN_PROCESO: Se inicia el trabajo<br/>ESTPED[id,"EN_PROCESO"]<br/>+ SALIDA de materiales
    APROBADO --> CANCELADO: Cliente cancela
    
    EN_PROCESO --> LISTO_ENTREGA: Trabajo terminado<br/>ESTPED[id,"LISTO_ENTREGA"]
    EN_PROCESO --> CANCELADO: Problema durante trabajo
    
    LISTO_ENTREGA --> ENTREGADO: Cliente recoge<br/>+ Pago completo<br/>INSPAG[id,monto,...]<br/>ESTPED[id,"ENTREGADO"]
    LISTO_ENTREGA --> CANCELADO: Cliente no recoge
    
    ENTREGADO --> [*]: Pedido completado<br/>Opcional: INSRES[...]
    CANCELADO --> [*]
    
    note right of PENDIENTE_PRESUPUESTO
        Estado inicial
        Esperando confirmación
    end note
    
    note right of EN_PROCESO
        Consumo de inventario
        Puede asignarse a ayudante
    end note
    
    note right of ENTREGADO
        Genera métrica de ingresos
        Cliente puede dejar reseña
    end note
```

---

## 5. Flujo de Inventario (Costo Promedio Ponderado)

```mermaid
graph TB
    subgraph "COMPRA DE MATERIAL"
        A1[Propietaria compra<br/>10m tela a Bs.20/m]
        A2[INGRES#91;8,10,20,1#93;]
        A3{Stock previo?}
        A4[Stock: 0m<br/>Costo: Bs.0]
        A5[Calcular nuevo CPP:<br/>0 + 200 / 0 + 10 = Bs.20/m]
        A6[Stock actualizado: 10m<br/>CPP: Bs.20/m]
    end
    
    subgraph "SEGUNDA COMPRA"
        B1[Compra adicional<br/>5m tela a Bs.25/m]
        B2[INGRES#91;8,5,25,1#93;]
        B3[CPP actual: Bs.20/m<br/>Stock: 10m<br/>Valor total: Bs.200]
        B4[Valor nuevo: 5m × Bs.25 = Bs.125]
        B5[Nuevo CPP:<br/>200 + 125 / 10 + 5<br/>= Bs.21.67/m]
        B6[Stock actualizado: 15m<br/>CPP: Bs.21.67/m]
    end
    
    subgraph "USO EN PEDIDO"
        C1[Pedido #45 requiere<br/>3m de tela]
        C2[SALIDA#91;8,45,3,1#93;]
        C3[Stock: 15m → 12m]
        C4[Costo del pedido:<br/>3m × Bs.21.67 = Bs.65]
        C5[Pedido.costoMateriales<br/>+= Bs.65]
        C6[Stock actualizado: 12m<br/>CPP sin cambio: Bs.21.67/m]
    end
    
    A1 --> A2
    A2 --> A3
    A3 -->|Sí| A4
    A4 --> A5
    A5 --> A6
    
    A6 --> B1
    B1 --> B2
    B2 --> B3
    B3 --> B4
    B4 --> B5
    B5 --> B6
    
    B6 --> C1
    C1 --> C2
    C2 --> C3
    C3 --> C4
    C4 --> C5
    C5 --> C6
    
    style A6 fill:#d5e8d4
    style B6 fill:#d5e8d4
    style C6 fill:#d5e8d4
    style C5 fill:#ffe6cc
```

---

## 6. Dashboard de Métricas en Tiempo Real

```mermaid
graph LR
    subgraph "COMANDOS DISPONIBLES"
        CMD1[DASHB#91;*#93;]
        CMD2[REPREN#91;fecha1,fecha2#93;]
        CMD3[LISINV#91;*#93;]
    end
    
    subgraph "REPORTES GENERADOS"
        R1[📊 Dashboard de Pedidos<br/>- Pendientes: 5<br/>- En Proceso: 12<br/>- Listos: 4<br/>- Entregados: 145]
        
        R2[💰 Reporte Financiero<br/>- Ingresos: Bs.14,300<br/>- Costos: Bs.8,600<br/>- Margen: 39.9%<br/>- Pedidos: 26]
        
        R3[📦 Estado Inventario<br/>- Items totales: 45<br/>- Stock bajo: 3⚠️<br/>- Stock OK: 38✅<br/>- Valor: Bs.8,450]
    end
    
    CMD1 -->|Consulta| R1
    CMD2 -->|Consulta| R2
    CMD3 -->|Consulta| R3
    
    R1 -->|Email| OWNER[Propietaria]
    R2 -->|Email| OWNER
    R3 -->|Email| OWNER
    
    style R1 fill:#fff2cc
    style R2 fill:#d5e8d4
    style R3 fill:#ffe6cc
```

---

## 7. Arquitectura en Capas

```mermaid
graph TD
    subgraph "CAPA DE PRESENTACIÓN"
        UI1[Email Cliente<br/>Gmail, Outlook, etc]
    end
    
    subgraph "CAPA DE INTERFAZ"
        INT1[POP3/SMTP<br/>Protocolo de Correo]
        INT2[REST API<br/>Endpoints de prueba]
    end
    
    subgraph "CAPA DE APLICACIÓN"
        APP1[EmailMonitoringService]
        APP2[CommandProcessor]
        APP3[Validadores]
    end
    
    subgraph "CAPA DE NEGOCIO"
        BIZ1[UsuarioService]
        BIZ2[PedidoService]
        BIZ3[InventarioService]
        BIZ4[PagoService]
        BIZ5[ReporteService]
    end
    
    subgraph "CAPA DE PERSISTENCIA"
        PER1[Repositories<br/>Spring Data JPA]
        PER2[Entities<br/>JPA/Hibernate]
    end
    
    subgraph "CAPA DE DATOS"
        DATA[(PostgreSQL<br/>db_grupo07sa)]
    end
    
    UI1 --> INT1
    UI1 --> INT2
    
    INT1 --> APP1
    INT2 --> APP2
    
    APP1 --> APP2
    APP2 --> APP3
    APP3 --> BIZ1
    APP3 --> BIZ2
    APP3 --> BIZ3
    APP3 --> BIZ4
    APP3 --> BIZ5
    
    BIZ1 --> PER1
    BIZ2 --> PER1
    BIZ3 --> PER1
    BIZ4 --> PER1
    BIZ5 --> PER1
    
    PER1 --> PER2
    PER2 --> DATA
    
    style UI1 fill:#ffe6cc
    style INT1 fill:#dae8fc
    style APP1 fill:#fff2cc
    style BIZ1 fill:#d5e8d4
    style PER1 fill:#f8cecc
    style DATA fill:#e1d5e7
```

---

## 8. Integración de Casos de Uso

```mermaid
mindmap
  root((Sistema<br/>Confecciones<br/>Soledad))
    CU1: Usuarios
      LISUSR
      INSUSR
      UPDUSR
      DELUSR
      BUSUSR
    CU2: Portafolio
      LISPOR
      INSPOR
    CU3: Pedidos
      LISPED
      INSPED
      ESTPED
      BUSPED
    CU4: Inventario
      LISINV
      INSINV
      INGRES
      SALIDA
    CU5: Promociones
      LISPRO
      INSPRO
    CU6: Reseñas
      LISRES
      INSRES
      APRRES
    CU7: Pagos
      LISPAG
      INSPAG
    CU8: Reportes
      REPREN
      DASHB
      
```

---

## 9. Flujo de Datos - Vista General

```mermaid
flowchart TB
    START([Usuario envía correo])
    
    READ[EmailMonitoringService<br/>lee correo cada 30s]
    
    PARSE{CommandProcessor<br/>parsea comando}
    
    VALID{¿Formato<br/>válido?}
    
    ROUTE{¿Qué<br/>comando?}
    
    SERV1[UsuarioService]
    SERV2[PedidoService]
    SERV3[InventarioService]
    SERV4[PagoService]
    SERV5[Otros servicios...]
    
    DB[(PostgreSQL<br/>Transacción)]
    
    RESP[Generar respuesta]
    
    SEND[Enviar email<br/>con resultado]
    
    DEL[Eliminar correo<br/>procesado]
    
    END([Usuario recibe<br/>respuesta])
    
    START --> READ
    READ --> PARSE
    PARSE --> VALID
    
    VALID -->|No| RESP
    VALID -->|Sí| ROUTE
    
    ROUTE -->|LISUSR, INSUSR...| SERV1
    ROUTE -->|LISPED, INSPED...| SERV2
    ROUTE -->|LISINV, INGRES...| SERV3
    ROUTE -->|LISPAG, INSPAG...| SERV4
    ROUTE -->|Otros| SERV5
    
    SERV1 --> DB
    SERV2 --> DB
    SERV3 --> DB
    SERV4 --> DB
    SERV5 --> DB
    
    DB --> RESP
    RESP --> SEND
    SEND --> DEL
    DEL --> END
    
    style START fill:#d5e8d4
    style END fill:#d5e8d4
    style VALID fill:#fff2cc
    style ROUTE fill:#fff2cc
    style DB fill:#f8cecc
```

---

## 10. Timeline de un Pedido Completo

```mermaid
gantt
    title Ciclo de Vida de un Pedido - Ejemplo Real
    dateFormat YYYY-MM-DD
    
    section Cliente
    Solicita servicio           :a1, 2025-11-10, 1d
    Aprueba presupuesto        :a2, 2025-11-11, 1d
    Espera trabajo             :a3, 2025-11-12, 5d
    Recoge y paga              :a4, 2025-11-17, 1d
    Deja reseña                :a5, 2025-11-18, 1d
    
    section Sistema
    Crea pedido (INSPED)       :b1, 2025-11-10, 1d
    Actualiza a APROBADO       :b2, 2025-11-11, 1d
    Registra uso materiales    :b3, 2025-11-12, 1d
    Actualiza a EN_PROCESO     :b4, 2025-11-12, 5d
    Actualiza a LISTO          :b5, 2025-11-17, 1d
    Registra pago (INSPAG)     :b6, 2025-11-17, 1d
    Actualiza a ENTREGADO      :b7, 2025-11-17, 1d
    Registra reseña (INSRES)   :b8, 2025-11-18, 1d
    
    section Taller
    Asigna a ayudante          :c1, 2025-11-12, 1d
    Ejecuta trabajo            :c2, 2025-11-13, 4d
    Control de calidad         :c3, 2025-11-17, 1d
```

---

## Cómo usar estos diagramas

### Opción 1: Mermaid Chart (Recomendado)
1. Ve a https://www.mermaidchart.com/
2. Copia cualquier bloque de código entre los \`\`\`mermaid
3. Pégalo en el editor
4. Exporta como PNG o SVG

### Opción 2: GitHub
- Crea un archivo `.md` en tu repositorio
- Pega este contenido
- GitHub renderiza Mermaid automáticamente

### Opción 3: VS Code
- Instala extensión "Markdown Preview Mermaid Support"
- Abre este archivo
- Vista previa (Ctrl+Shift+V)

### Opción 4: draw.io
- Para los diagramas más complejos, usa los archivos XML que ya tienes
- Importa en https://app.diagrams.net/

---

**Fecha:** 14 de Noviembre, 2025  
**Sistema:** Confecciones Soledad v1.0  
**Diagramas:** 10 visualizaciones profesionales


