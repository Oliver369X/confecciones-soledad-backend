package com.confecciones.soledad.controller;

import com.confecciones.soledad.service.CommandProcessor;
import com.confecciones.soledad.service.EmailMonitoringService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Controlador REST para testing manual del sistema
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EmailTestController {
    
    private final EmailMonitoringService emailMonitoringService;
    private final CommandProcessor commandProcessor;
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "OK");
        response.put("service", "Confecciones Soledad - Email Command System");
        response.put("version", "1.0.0");
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/process-emails")
    public ResponseEntity<Map<String, String>> processEmails() {
        emailMonitoringService.processEmailsManually();
        
        Map<String, String> response = new HashMap<>();
        response.put("status", "OK");
        response.put("message", "Correos procesados manualmente");
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/test-command")
    public ResponseEntity<Map<String, String>> testCommand(
            @RequestParam String subject,
            @RequestParam(required = false, defaultValue = "test@ejemplo.com") String senderEmail) {
        
        String result = commandProcessor.processCommand(subject);
        
        Map<String, String> response = new HashMap<>();
        response.put("comando", subject);
        response.put("remitente", senderEmail);
        response.put("respuesta", result);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/commands")
    public ResponseEntity<Map<String, Object>> getCommands() {
        Map<String, Object> commands = new HashMap<>();
        
        commands.put("CU1_GestionUsuarios", new String[]{
                "LISUSR[\"*\"]",
                "INSUSR[\"nombre\",\"email\",\"rol\",\"telefono\"]",
                "UPDUSR[\"id\",\"nombre\",\"email\",\"rol\",\"telefono\"]",
                "DELUSR[\"id\"]",
                "BUSUSR[\"id\"]"
        });
        
        commands.put("CU3_GestionPedidos", new String[]{
                "LISPED[\"*\"]",
                "INSPED[\"clienteId\",\"tipoServicio\",\"descripcion\",\"presupuesto\",\"fechaEntrega\"]",
                "ESTPED[\"pedidoId\",\"nuevoEstado\"]",
                "BUSPED[\"id\"]"
        });
        
        commands.put("CU4_GestionInventario", new String[]{
                "LISINV[\"*\"]",
                "INSINV[\"nombre\",\"unidadMedida\",\"stockInicial\"]",
                "INGRES[\"itemId\",\"cantidad\",\"costoUnitario\",\"usuarioId\"]",
                "SALIDA[\"itemId\",\"pedidoId\",\"cantidad\",\"usuarioId\"]"
        });
        
        commands.put("CU5_GestionPromociones", new String[]{
                "LISPRO[\"*\"]",
                "INSPRO[\"codigo\",\"descripcion\",\"tipo\",\"valor\",\"fechaInicio\",\"fechaFin\"]"
        });
        
        commands.put("CU6_GestionResenas", new String[]{
                "LISRES[\"*\"]",
                "INSRES[\"pedidoId\",\"clienteId\",\"calificacion\",\"comentario\"]",
                "APRRES[\"resenaId\"]"
        });
        
        commands.put("CU7_GestionPagos", new String[]{
                "LISPAG[\"pedidoId\"]",
                "INSPAG[\"pedidoId\",\"monto\",\"metodoPago\",\"confirmadoPorId\"]"
        });
        
        commands.put("CU2_GestionPortafolio", new String[]{
                "LISPOR[\"*\"]",
                "INSPOR[\"titulo\",\"descripcion\",\"imgPrincipal\",\"imgAntes\",\"imgDespues\"]"
        });
        
        commands.put("CU8_Reportes", new String[]{
                "REPREN[\"fechaInicio\",\"fechaFin\"]",
                "DASHB[\"*\"]"
        });
        
        return ResponseEntity.ok(commands);
    }
    
    @GetMapping("/help")
    public ResponseEntity<Map<String, Object>> help() {
        Map<String, Object> help = new HashMap<>();
        
        help.put("CU1_GestionUsuarios", new Object[]{
                Map.of("syntax", "LISUSR[\"*\"]", "desc", "Listar todos los usuarios"),
                Map.of("syntax", "INSUSR[\"nombre\",\"email\",\"rol\",\"telefono\"]", "desc", "Insertar un nuevo usuario (roles: PROPIETARIO, AYUDANTE, CLIENTE)"),
                Map.of("syntax", "UPDUSR[\"id\",\"nombre\",\"email\",\"rol\",\"telefono\"]", "desc", "Actualizar un usuario por ID"),
                Map.of("syntax", "DELUSR[\"id\"]", "desc", "Eliminar un usuario por ID"),
                Map.of("syntax", "BUSUSR[\"id\"]", "desc", "Buscar un usuario por ID")
        });
        
        help.put("CU3_GestionPedidos", new Object[]{
                Map.of("syntax", "LISPED[\"*\"]", "desc", "Listar todos los pedidos"),
                Map.of("syntax", "INSPED[\"clienteId\",\"tipoServicio\",\"descripcion\",\"presupuesto\",\"fechaEntrega\"]", "desc", "Insertar pedido (tipos: ARREGLO, CONFECCION; fecha: yyyy-MM-dd)"),
                Map.of("syntax", "ESTPED[\"pedidoId\",\"nuevoEstado\"]", "desc", "Actualizar estado del pedido"),
                Map.of("syntax", "BUSPED[\"id\"]", "desc", "Buscar un pedido por ID")
        });
        
        help.put("CU4_GestionInventario", new Object[]{
                Map.of("syntax", "LISINV[\"*\"]", "desc", "Listar inventario"),
                Map.of("syntax", "INSINV[\"nombre\",\"unidadMedida\",\"stockInicial\"]", "desc", "Crear ítem de inventario"),
                Map.of("syntax", "INGRES[\"itemId\",\"cantidad\",\"costoUnitario\",\"usuarioId\"]", "desc", "Registrar ingreso de inventario"),
                Map.of("syntax", "SALIDA[\"itemId\",\"pedidoId\",\"cantidad\",\"usuarioId\"]", "desc", "Registrar salida hacia un pedido")
        });
        
        help.put("CU5_GestionPromociones", new Object[]{
                Map.of("syntax", "LISPRO[\"*\"]", "desc", "Listar promociones"),
                Map.of("syntax", "INSPRO[\"codigo\",\"descripcion\",\"tipo\",\"valor\",\"fechaInicio\",\"fechaFin\"]", "desc", "Crear promoción (tipos: PORCENTAJE, MONTO_FIJO)")
        });
        
        help.put("CU6_GestionResenas", new Object[]{
                Map.of("syntax", "LISRES[\"*\"]", "desc", "Listar reseñas publicadas"),
                Map.of("syntax", "INSRES[\"pedidoId\",\"clienteId\",\"calificacion\",\"comentario\"]", "desc", "Crear reseña (calificación 1..5)"),
                Map.of("syntax", "APRRES[\"resenaId\"]", "desc", "Aprobar reseña")
        });
        
        help.put("CU7_GestionPagos", new Object[]{
                Map.of("syntax", "LISPAG[\"pedidoId\"]", "desc", "Listar pagos de un pedido"),
                Map.of("syntax", "INSPAG[\"pedidoId\",\"monto\",\"metodoPago\",\"confirmadoPorId\"]", "desc", "Registrar pago")
        });
        
        help.put("CU2_GestionPortafolio", new Object[]{
                Map.of("syntax", "LISPOR[\"*\"]", "desc", "Listar portafolio"),
                Map.of("syntax", "INSPOR[\"titulo\",\"descripcion\",\"imgPrincipal\",\"imgAntes\",\"imgDespues\"]", "desc", "Crear ítem de portafolio")
        });
        
        help.put("CU8_Reportes", new Object[]{
                Map.of("syntax", "REPREN[\"fechaInicio\",\"fechaFin\"]", "desc", "Reporte de rentabilidad (fecha: yyyy-MM-dd)"),
                Map.of("syntax", "DASHB[\"*\"]", "desc", "Dashboard de pedidos")
        });
        
        return ResponseEntity.ok(help);
    }
}

