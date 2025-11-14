package com.confecciones.soledad.service;

import com.confecciones.soledad.model.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Procesador de comandos recibidos por correo electrónico
 * Todos los comandos siguen el formato: COMANDO["param1","param2",...]
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CommandProcessor {
    
    private final UsuarioService usuarioService;
    private final PedidoService pedidoService;
    private final InventarioService inventarioService;
    private final PromocionService promocionService;
    private final PagoService pagoService;
    private final ResenaService resenaService;
    private final PortafolioService portafolioService;
    private final ReporteService reporteService;
    
    private static final Pattern COMMAND_PATTERN = Pattern.compile("^(\\w+)\\[(.*)\\]$");
    
    public String processCommand(String subject) {
        try {
            log.info("Procesando comando: {}", subject);
            
            // Normalizar comillas: convertir comillas curvas a comillas rectas
            String normalizedSubject = subject.trim()
                .replace("\u201C", "\"")  // Comilla curva izquierda "
                .replace("\u201D", "\"")  // Comilla curva derecha "
                .replace("\u2018", "\"")  // Comilla simple izquierda '
                .replace("\u2019", "\""); // Comilla simple derecha '
            
            // Parsear el comando
            Matcher matcher = COMMAND_PATTERN.matcher(normalizedSubject);
            if (!matcher.matches()) {
                return "Error: Formato de comando invalido. Use: COMANDO[\"parametros\"]\n\n" +
                       "Ejemplo correcto: LISUSR[\"*\"]\n" +
                       "Asegurese de usar comillas rectas (\") no comillas curvas";
            }
            
            String command = matcher.group(1).toUpperCase();
            String paramsStr = matcher.group(2);
            
            // Extraer parámetros
            String[] params = parseParameters(paramsStr);
            
            // Ejecutar comando
            return executeCommand(command, params);
            
        } catch (Exception e) {
            log.error("Error procesando comando: {}", e.getMessage(), e);
            return "Error: " + e.getMessage();
        }
    }
    
    private String[] parseParameters(String paramsStr) {
        // Si el parámetro es simple (como "*"), aceptarlo sin comillas también
        if (paramsStr.trim().equals("*")) {
            return new String[]{"*"};
        }
        
        // Parsear parámetros entre comillas (acepta comillas rectas y curvas)
        // Usa Unicode escapes: \u201C=" \u201D=" \u0022="
        Pattern paramPattern = Pattern.compile("[\"\u201C\u201D]([^\"\u201C\u201D]*)[\"\u201C\u201D]");
        Matcher matcher = paramPattern.matcher(paramsStr);
        
        List<String> params = new java.util.ArrayList<>();
        while (matcher.find()) {
            params.add(matcher.group(1));
        }
        
        return params.toArray(new String[0]);
    }
    
    private String executeCommand(String command, String[] params) {
        return switch (command) {
            // CU1: Gestión de Usuarios
            case "LISUSR" -> listarUsuarios(params);
            case "INSUSR" -> insertarUsuario(params);
            case "UPDUSR" -> actualizarUsuario(params);
            case "DELUSR" -> eliminarUsuario(params);
            case "BUSUSR" -> buscarUsuario(params);
            
            // CU3: Gestión de Pedidos
            case "LISPED" -> listarPedidos(params);
            case "INSPED" -> insertarPedido(params);
            case "UPDPED" -> actualizarPedido(params);
            case "ESTPED" -> actualizarEstadoPedido(params);
            case "BUSPED" -> buscarPedido(params);
            
            // CU4: Gestión de Inventario
            case "LISINV" -> listarInventario(params);
            case "INSINV" -> insertarInventario(params);
            case "INGRES" -> registrarIngreso(params);
            case "SALIDA" -> registrarSalida(params);
            
            // CU5: Gestión de Promociones
            case "LISPRO" -> listarPromociones(params);
            case "INSPRO" -> insertarPromocion(params);
            case "UPDPRO" -> actualizarPromocion(params);
            
            // CU6: Gestión de Reseñas
            case "LISRES" -> listarResenas(params);
            case "INSRES" -> insertarResena(params);
            case "APRRES" -> aprobarResena(params);
            
            // CU7: Gestión de Pagos
            case "LISPAG" -> listarPagos(params);
            case "INSPAG" -> insertarPago(params);
            
            // CU2: Gestión de Portafolio
            case "LISPOR" -> listarPortafolio(params);
            case "INSPOR" -> insertarPortafolio(params);
            
            // CU8: Reportes
            case "REPREN" -> reporteRentabilidad(params);
            case "DASHB" -> dashboard(params);
            
            // Ayuda general
            case "HELP" -> help(params);
            
            default -> "Error: Comando no reconocido. Comandos disponibles: HELP, LISUSR, INSUSR, LISPED, INSPED, LISINV, INSINV, LISPRO, INSPRO, LISRES, INSRES, LISPAG, INSPAG, LISPOR, INSPOR, REPREN, DASHB. Use HELP[\"*\"] para ver detalles.";
        };
    }
    
    // ===== CU1: Gestión de Usuarios =====
    
    private String listarUsuarios(String[] params) {
        List<Usuario> usuarios = usuarioService.listarTodosLosUsuarios();
        
        if (usuarios.isEmpty()) {
            return "No hay usuarios registrados.";
        }
        
        StringBuilder sb = new StringBuilder("=== Listado de Usuarios ===\n\n");
        for (Usuario u : usuarios) {
            sb.append(String.format("ID: %d | Nombre: %s | Email: %s | Rol: %s | Teléfono: %s\n",
                    u.getUsuarioId(), u.getNombreCompleto(), u.getEmail(), u.getRol(), u.getTelefono()));
        }
        
        return sb.toString();
    }
    
    private String insertarUsuario(String[] params) {
        // INSUSR["nombre","email","rol","telefono"]
        if (params.length < 4) {
            return "Error: Parámetros insuficientes. Use: INSUSR[\"nombre\",\"email\",\"rol\",\"telefono\"]";
        }
        
        Usuario usuario = new Usuario();
        usuario.setNombreCompleto(params[0]);
        usuario.setEmail(params[1]);
        usuario.setRol(Usuario.Rol.valueOf(params[2].toUpperCase()));
        usuario.setTelefono(params[3]);
        
        usuarioService.crearUsuario(usuario);
        return "Éxito: Usuario creado correctamente.";
    }
    
    private String actualizarUsuario(String[] params) {
        // UPDUSR["id","nombre","email","rol","telefono"]
        if (params.length < 5) {
            return "Error: Parámetros insuficientes. Use: UPDUSR[\"id\",\"nombre\",\"email\",\"rol\",\"telefono\"]";
        }
        
        Long id = Long.parseLong(params[0]);
        Usuario usuario = new Usuario();
        usuario.setNombreCompleto(params[1]);
        usuario.setEmail(params[2]);
        usuario.setRol(Usuario.Rol.valueOf(params[3].toUpperCase()));
        usuario.setTelefono(params[4]);
        
        usuarioService.actualizarUsuario(id, usuario);
        return "Éxito: Usuario actualizado correctamente.";
    }
    
    private String eliminarUsuario(String[] params) {
        // DELUSR["id"]
        if (params.length < 1) {
            return "Error: Parámetros insuficientes. Use: DELUSR[\"id\"]";
        }
        
        Long id = Long.parseLong(params[0]);
        usuarioService.eliminarUsuario(id);
        return "Éxito: Usuario eliminado correctamente.";
    }
    
    private String buscarUsuario(String[] params) {
        // BUSUSR["id"]
        if (params.length < 1) {
            return "Error: Parámetros insuficientes. Use: BUSUSR[\"id\"]";
        }
        
        Long id = Long.parseLong(params[0]);
        Usuario usuario = usuarioService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        
        return String.format("Usuario encontrado:\nID: %d\nNombre: %s\nEmail: %s\nRol: %s\nTeléfono: %s",
                usuario.getUsuarioId(), usuario.getNombreCompleto(), usuario.getEmail(), 
                usuario.getRol(), usuario.getTelefono());
    }
    
    // ===== CU3: Gestión de Pedidos =====
    
    private String listarPedidos(String[] params) {
        List<Pedido> pedidos = pedidoService.listarTodosLosPedidos();
        
        if (pedidos.isEmpty()) {
            return "No hay pedidos registrados.";
        }
        
        StringBuilder sb = new StringBuilder("=== Listado de Pedidos ===\n\n");
        for (Pedido p : pedidos) {
            sb.append(String.format("ID: %d | Cliente: %s | Tipo: %s | Estado: %s | Presupuesto: Bs. %.2f\n",
                    p.getPedidoId(), p.getCliente().getNombreCompleto(), p.getTipoServicio(), 
                    p.getEstado(), p.getPresupuestoTotal()));
        }
        
        return sb.toString();
    }
    
    private String insertarPedido(String[] params) {
        // INSPED["clienteId","tipoServicio","descripcion","presupuesto","fechaEntrega"]
        if (params.length < 5) {
            return "Error: Parámetros insuficientes. Use: INSPED[\"clienteId\",\"tipoServicio\",\"descripcion\",\"presupuesto\",\"fechaEntrega\"]";
        }
        
        Long clienteId = Long.parseLong(params[0]);
        Pedido.TipoServicio tipo = Pedido.TipoServicio.valueOf(params[1].toUpperCase());
        String descripcion = params[2];
        BigDecimal presupuesto = new BigDecimal(params[3]);
        LocalDate fechaEntrega = LocalDate.parse(params[4], DateTimeFormatter.ISO_DATE);
        
        Pedido pedido = pedidoService.crearPedido(clienteId, tipo, descripcion, presupuesto, fechaEntrega);
        return String.format("Éxito: Pedido creado correctamente. ID: %d", pedido.getPedidoId());
    }
    
    private String actualizarPedido(String[] params) {
        return "Comando UPDPED pendiente de implementación completa.";
    }
    
    private String actualizarEstadoPedido(String[] params) {
        // ESTPED["pedidoId","nuevoEstado"]
        if (params.length < 2) {
            return "Error: Parámetros insuficientes. Use: ESTPED[\"pedidoId\",\"nuevoEstado\"]";
        }
        
        Long pedidoId = Long.parseLong(params[0]);
        Pedido.Estado estado = Pedido.Estado.valueOf(params[1].toUpperCase());
        
        pedidoService.actualizarEstado(pedidoId, estado);
        return "Éxito: Estado del pedido actualizado correctamente.";
    }
    
    private String buscarPedido(String[] params) {
        // BUSPED["id"]
        if (params.length < 1) {
            return "Error: Parámetros insuficientes. Use: BUSPED[\"id\"]";
        }
        
        Long id = Long.parseLong(params[0]);
        Pedido pedido = pedidoService.buscarPorId(id);
        
        return String.format("Pedido encontrado:\nID: %d\nCliente: %s\nTipo: %s\nEstado: %s\nDescripción: %s\nPresupuesto: Bs. %.2f\nCosto materiales: Bs. %.2f",
                pedido.getPedidoId(), pedido.getCliente().getNombreCompleto(), 
                pedido.getTipoServicio(), pedido.getEstado(), pedido.getDescripcionPrenda(),
                pedido.getPresupuestoTotal(), pedido.getCostoMaterialesTotal());
    }
    
    // ===== CU4: Gestión de Inventario =====
    
    private String listarInventario(String[] params) {
        List<InventarioItem> items = inventarioService.listarTodosLosItems();
        
        if (items.isEmpty()) {
            return "No hay ítems de inventario registrados.";
        }
        
        StringBuilder sb = new StringBuilder("=== Inventario ===\n\n");
        for (InventarioItem item : items) {
            sb.append(String.format("ID: %d | Nombre: %s | Stock: %.2f %s | Costo promedio: Bs. %.2f\n",
                    item.getItemId(), item.getNombre(), item.getStockActual(), 
                    item.getUnidadMedida(), item.getCostoPromedioPonderado()));
        }
        
        return sb.toString();
    }
    
    private String insertarInventario(String[] params) {
        // INSINV["nombre","unidadMedida","stockInicial"]
        if (params.length < 3) {
            return "Error: Parámetros insuficientes. Use: INSINV[\"nombre\",\"unidadMedida\",\"stockInicial\"]";
        }
        
        String nombre = params[0];
        String unidadMedida = params[1];
        BigDecimal stockInicial = new BigDecimal(params[2]);
        
        inventarioService.crearItem(nombre, unidadMedida, stockInicial);
        return "Éxito: Ítem de inventario creado correctamente.";
    }
    
    private String registrarIngreso(String[] params) {
        // INGRES["itemId","cantidad","costoUnitario","usuarioId"]
        if (params.length < 4) {
            return "Error: Parámetros insuficientes. Use: INGRES[\"itemId\",\"cantidad\",\"costoUnitario\",\"usuarioId\"]";
        }
        
        Long itemId = Long.parseLong(params[0]);
        BigDecimal cantidad = new BigDecimal(params[1]);
        BigDecimal costoUnitario = new BigDecimal(params[2]);
        Long usuarioId = Long.parseLong(params[3]);
        
        inventarioService.registrarIngreso(itemId, cantidad, costoUnitario, usuarioId);
        return "Éxito: Ingreso de inventario registrado correctamente.";
    }
    
    private String registrarSalida(String[] params) {
        // SALIDA["itemId","pedidoId","cantidad","usuarioId"]
        if (params.length < 4) {
            return "Error: Parámetros insuficientes. Use: SALIDA[\"itemId\",\"pedidoId\",\"cantidad\",\"usuarioId\"]";
        }
        
        Long itemId = Long.parseLong(params[0]);
        Long pedidoId = Long.parseLong(params[1]);
        BigDecimal cantidad = new BigDecimal(params[2]);
        Long usuarioId = Long.parseLong(params[3]);
        
        inventarioService.registrarSalida(itemId, pedidoId, cantidad, usuarioId);
        return "Éxito: Salida de inventario registrada correctamente.";
    }
    
    // ===== CU5: Gestión de Promociones =====
    
    private String listarPromociones(String[] params) {
        List<Promocion> promociones = promocionService.listarTodasLasPromociones();
        
        if (promociones.isEmpty()) {
            return "No hay promociones registradas.";
        }
        
        StringBuilder sb = new StringBuilder("=== Promociones ===\n\n");
        for (Promocion p : promociones) {
            sb.append(String.format("ID: %d | Código: %s | Tipo: %s | Valor: %.2f | Vigencia: %s a %s | Activa: %s\n",
                    p.getPromocionId(), p.getCodigo(), p.getTipoDescuento(), p.getValorDescuento(),
                    p.getFechaInicio(), p.getFechaFin(), p.getActiva() ? "Sí" : "No"));
        }
        
        return sb.toString();
    }
    
    private String insertarPromocion(String[] params) {
        // INSPRO["codigo","descripcion","tipo","valor","fechaInicio","fechaFin"]
        if (params.length < 6) {
            return "Error: Parámetros insuficientes. Use: INSPRO[\"codigo\",\"descripcion\",\"tipo\",\"valor\",\"fechaInicio\",\"fechaFin\"]";
        }
        
        String codigo = params[0];
        String descripcion = params[1];
        Promocion.TipoDescuento tipo = Promocion.TipoDescuento.valueOf(params[2].toUpperCase());
        BigDecimal valor = new BigDecimal(params[3]);
        LocalDate fechaInicio = LocalDate.parse(params[4], DateTimeFormatter.ISO_DATE);
        LocalDate fechaFin = LocalDate.parse(params[5], DateTimeFormatter.ISO_DATE);
        
        promocionService.crearPromocion(codigo, descripcion, tipo, valor, fechaInicio, fechaFin);
        return "Éxito: Promoción creada correctamente.";
    }
    
    private String actualizarPromocion(String[] params) {
        return "Comando UPDPRO pendiente de implementación completa.";
    }
    
    // ===== CU6: Gestión de Reseñas =====
    
    private String listarResenas(String[] params) {
        List<Resena> resenas = resenaService.listarResenasPublicadas();
        
        if (resenas.isEmpty()) {
            return "No hay reseñas publicadas.";
        }
        
        StringBuilder sb = new StringBuilder("=== Reseñas Publicadas ===\n\n");
        for (Resena r : resenas) {
            sb.append(String.format("ID: %d | Pedido: %d | Cliente: %s | Calificación: %d/5 | Comentario: %s\n",
                    r.getResenaId(), r.getPedido().getPedidoId(), r.getCliente().getNombreCompleto(),
                    r.getCalificacion(), r.getComentario()));
        }
        
        return sb.toString();
    }
    
    private String insertarResena(String[] params) {
        // INSRES["pedidoId","clienteId","calificacion","comentario"]
        if (params.length < 4) {
            return "Error: Parámetros insuficientes. Use: INSRES[\"pedidoId\",\"clienteId\",\"calificacion\",\"comentario\"]";
        }
        
        Long pedidoId = Long.parseLong(params[0]);
        Long clienteId = Long.parseLong(params[1]);
        Integer calificacion = Integer.parseInt(params[2]);
        String comentario = params[3];
        
        resenaService.crearResena(pedidoId, clienteId, calificacion, comentario);
        return "Éxito: Reseña creada correctamente. Esperando aprobación.";
    }
    
    private String aprobarResena(String[] params) {
        // APRRES["resenaId"]
        if (params.length < 1) {
            return "Error: Parámetros insuficientes. Use: APRRES[\"resenaId\"]";
        }
        
        Long resenaId = Long.parseLong(params[0]);
        resenaService.aprobarResena(resenaId);
        return "Éxito: Reseña aprobada y publicada.";
    }
    
    // ===== CU7: Gestión de Pagos =====
    
    private String listarPagos(String[] params) {
        // LISPAG["pedidoId"]
        if (params.length < 1) {
            return "Error: Parámetros insuficientes. Use: LISPAG[\"pedidoId\"]";
        }
        
        Long pedidoId = Long.parseLong(params[0]);
        List<Pago> pagos = pagoService.listarPagosPorPedido(pedidoId);
        
        if (pagos.isEmpty()) {
            return "No hay pagos registrados para este pedido.";
        }
        
        StringBuilder sb = new StringBuilder("=== Pagos del Pedido ===\n\n");
        for (Pago p : pagos) {
            sb.append(String.format("ID: %d | Monto: Bs. %.2f | Método: %s | Fecha: %s\n",
                    p.getPagoId(), p.getMonto(), p.getMetodoPago(), p.getFechaPago()));
        }
        
        BigDecimal total = pagoService.calcularTotalPagado(pedidoId);
        sb.append(String.format("\nTotal pagado: Bs. %.2f", total));
        
        return sb.toString();
    }
    
    private String insertarPago(String[] params) {
        // INSPAG["pedidoId","monto","metodoPago","confirmadoPorId"]
        if (params.length < 4) {
            return "Error: Parámetros insuficientes. Use: INSPAG[\"pedidoId\",\"monto\",\"metodoPago\",\"confirmadoPorId\"]";
        }
        
        Long pedidoId = Long.parseLong(params[0]);
        BigDecimal monto = new BigDecimal(params[1]);
        String metodoPago = params[2];
        Long confirmadoPorId = Long.parseLong(params[3]);
        
        pagoService.registrarPago(pedidoId, monto, metodoPago, confirmadoPorId);
        return "Éxito: Pago registrado correctamente.";
    }
    
    // ===== CU2: Gestión de Portafolio =====
    
    private String listarPortafolio(String[] params) {
        List<PortafolioItem> items = portafolioService.listarItemsPublicados();
        
        if (items.isEmpty()) {
            return "No hay ítems publicados en el portafolio.";
        }
        
        StringBuilder sb = new StringBuilder("=== Portafolio ===\n\n");
        for (PortafolioItem item : items) {
            sb.append(String.format("ID: %d | Título: %s | Descripción: %s\n",
                    item.getPortafolioId(), item.getTitulo(), item.getDescripcion()));
        }
        
        return sb.toString();
    }
    
    private String insertarPortafolio(String[] params) {
        // INSPOR["titulo","descripcion","imagenPrincipal","imagenAntes","imagenDespues"]
        if (params.length < 5) {
            return "Error: Parámetros insuficientes. Use: INSPOR[\"titulo\",\"descripcion\",\"imagenPrincipal\",\"imagenAntes\",\"imagenDespues\"]";
        }
        
        portafolioService.crearItem(params[0], params[1], params[2], params[3], params[4]);
        return "Éxito: Ítem de portafolio creado correctamente.";
    }
    
    // ===== CU8: Reportes =====
    
    private String reporteRentabilidad(String[] params) {
        // REPREN["fechaInicio","fechaFin"] (formato: yyyy-MM-dd)
        if (params.length < 2) {
            return "Error: Parámetros insuficientes. Use: REPREN[\"fechaInicio\",\"fechaFin\"]";
        }
        
        LocalDate fechaInicio = LocalDate.parse(params[0], DateTimeFormatter.ISO_DATE);
        LocalDate fechaFin = LocalDate.parse(params[1], DateTimeFormatter.ISO_DATE);
        
        var reporte = reporteService.generarReporteRentabilidad(
                fechaInicio.atStartOfDay(), 
                fechaFin.atTime(23, 59, 59));
        
        return String.format("=== Reporte de Rentabilidad ===\n\n" +
                "Período: %s a %s\n" +
                "Cantidad de pedidos: %d\n" +
                "Ingresos totales: Bs. %.2f\n" +
                "Costos de materiales: Bs. %.2f\n" +
                "Margen de ganancia: Bs. %.2f",
                fechaInicio, fechaFin,
                reporte.get("cantidadPedidos"),
                reporte.get("ingresosTotales"),
                reporte.get("costosMaterialesTotales"),
                reporte.get("margenGanancia"));
    }
    
    private String dashboard(String[] params) {
        var dashboard = reporteService.generarDashboard();
        
        return String.format("=== Dashboard ===\n\n" +
                "Pedidos Pendientes: %d\n" +
                "Pedidos Aprobados: %d\n" +
                "Pedidos En Proceso: %d\n" +
                "Pedidos Listos para Entrega: %d\n" +
                "Pedidos Entregados: %d\n" +
                "Pedidos Cancelados: %d",
                dashboard.get("pendientes"),
                dashboard.get("aprobados"),
                dashboard.get("enProceso"),
                dashboard.get("listosEntrega"),
                dashboard.get("entregados"),
                dashboard.get("cancelados"));
    }
    
    private String help(String[] params) {
        String filtro = params.length > 0 ? params[0].trim().toUpperCase() : "*";
        System.out.println("Filtro: " + filtro);
        String[][] comandos = {
                // CU1
                {"CU1", "LISUSR", "LISUSR[\"*\"]", "Listar todos los usuarios"},
                {"CU1", "INSUSR", "INSUSR[\"nombre\",\"email\",\"rol\",\"telefono\"]", "Crear usuario (roles: PROPIETARIO, AYUDANTE, CLIENTE)"},
                {"CU1", "UPDUSR", "UPDUSR[\"id\",\"nombre\",\"email\",\"rol\",\"telefono\"]", "Actualizar usuario"},
                {"CU1", "DELUSR", "DELUSR[\"id\"]", "Eliminar usuario por ID"},
                {"CU1", "BUSUSR", "BUSUSR[\"id\"]", "Buscar usuario por ID"},
                
                // CU3
                {"CU3", "LISPED", "LISPED[\"*\"]", "Listar pedidos"},
                {"CU3", "INSPED", "INSPED[\"clienteId\",\"tipoServicio\",\"descripcion\",\"presupuesto\",\"fechaEntrega\"]", "Crear pedido (tipo: ARREGLO/CONFECCION)"},
                {"CU3", "ESTPED", "ESTPED[\"pedidoId\",\"nuevoEstado\"]", "Cambiar estado del pedido"},
                {"CU3", "BUSPED", "BUSPED[\"id\"]", "Buscar pedido por ID"},
                
                // CU4
                {"CU4", "LISINV", "LISINV[\"*\"]", "Listar inventario"},
                {"CU4", "INSINV", "INSINV[\"nombre\",\"unidadMedida\",\"stockInicial\"]", "Crear ítem de inventario"},
                {"CU4", "INGRES", "INGRES[\"itemId\",\"cantidad\",\"costoUnitario\",\"usuarioId\"]", "Registrar ingreso de stock"},
                {"CU4", "SALIDA", "SALIDA[\"itemId\",\"pedidoId\",\"cantidad\",\"usuarioId\"]", "Registrar salida para un pedido"},
                
                // CU5
                {"CU5", "LISPRO", "LISPRO[\"*\"]", "Listar promociones"},
                {"CU5", "INSPRO", "INSPRO[\"codigo\",\"descripcion\",\"tipo\",\"valor\",\"fechaInicio\",\"fechaFin\"]", "Crear promoción (tipo: PORCENTAJE/MONTO_FIJO)"},
                
                // CU6
                {"CU6", "LISRES", "LISRES[\"*\"]", "Listar reseñas publicadas"},
                {"CU6", "INSRES", "INSRES[\"pedidoId\",\"clienteId\",\"calificacion\",\"comentario\"]", "Registrar reseña (1..5)"},
                {"CU6", "APRRES", "APRRES[\"resenaId\"]", "Aprobar reseña"},
                
                // CU7
                {"CU7", "LISPAG", "LISPAG[\"pedidoId\"]", "Listar pagos de un pedido"},
                {"CU7", "INSPAG", "INSPAG[\"pedidoId\",\"monto\",\"metodoPago\",\"confirmadoPorId\"]", "Registrar pago"},
                
                // CU2
                {"CU2", "LISPOR", "LISPOR[\"*\"]", "Listar ítems del portafolio"},
                {"CU2", "INSPOR", "INSPOR[\"titulo\",\"descripcion\",\"imgPrincipal\",\"imgAntes\",\"imgDespues\"]", "Crear ítem del portafolio"},
                
                // CU8
                {"CU8", "REPREN", "REPREN[\"fechaInicio\",\"fechaFin\"]", "Reporte de rentabilidad (yyyy-MM-dd)"},
                {"CU8", "DASHB", "DASHB[\"*\"]", "Dashboard de estados de pedidos"}
        };
        
        StringBuilder sb = new StringBuilder("=== Guía Rápida de Comandos ===\n\n");
        sb.append("Formato general: COMANDO[\"param1\",\"param2\",...]\n");
        sb.append("Ejemplo: INSPED[\"1\",\"ARREGLO\",\"Basta de pantalón\",\"150.00\",\"2025-11-30\"]\n");
        sb.append("Puedes filtrar con HELP[\"CU7\"] o HELP[\"INSPAG\"].\n\n");
        sb.append(String.format("%-6s | %-8s | %-55s | %s%n", "CU", "Comando", "Sintaxis", "Descripción"));
        sb.append("-----------------------------------------------------------------------------------------------\n");
        
        for (String[] info : comandos) {
            boolean coincide = "*".equals(filtro)
                    || info[0].equalsIgnoreCase(filtro)
                    || info[1].equalsIgnoreCase(filtro);
            if (coincide) {
                sb.append(String.format("%-6s | %-8s | %-55s | %s%n",
                        info[0], info[1], info[2], info[3]));
            }
        }
        
        return sb.toString();
    }
}

