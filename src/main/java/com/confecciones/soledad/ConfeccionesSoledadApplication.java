package com.confecciones.soledad;

import com.confecciones.soledad.service.EmailMonitoringService;
import com.confecciones.soledad.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@Slf4j
@SpringBootApplication
@EnableScheduling
@RequiredArgsConstructor
public class ConfeccionesSoledadApplication implements CommandLineRunner {
    
    private final EmailMonitoringService emailMonitoringService;
    private final UsuarioService usuarioService;
    
    public static void main(String[] args) {
        SpringApplication.run(ConfeccionesSoledadApplication.class, args);
    }
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("╔══════════════════════════════════════════════════════════════════╗");
        System.out.println("║   SISTEMA INTEGRAL DE GESTIÓN - CONFECCIONES SOLEDAD            ║");
        System.out.println("║   Sistema de Comandos por Correo Electrónico                    ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("Servidor de correo: mail.tecnoweb.org.bo");
        System.out.println("Email del sistema: grupo07sa@tecnoweb.org.bo");
        System.out.println("Base de datos: PostgreSQL - db_grupo07sa");
        System.out.println();
        System.out.println("═══════════════════ COMANDOS DISPONIBLES ════════════════════════");
        System.out.println();
        
        System.out.println("CU1 - GESTIÓN DE USUARIOS:");
        System.out.println("  LISUSR[\"*\"] - Listar todos los usuarios");
        System.out.println("  INSUSR[\"nombre\",\"email\",\"rol\",\"telefono\"] - Insertar usuario");
        System.out.println("  UPDUSR[\"id\",\"nombre\",\"email\",\"rol\",\"telefono\"] - Actualizar usuario");
        System.out.println("  DELUSR[\"id\"] - Eliminar usuario");
        System.out.println("  BUSUSR[\"id\"] - Buscar usuario");
        System.out.println();
        
        System.out.println("CU3 - GESTIÓN DE PEDIDOS:");
        System.out.println("  LISPED[\"*\"] - Listar todos los pedidos");
        System.out.println("  INSPED[\"clienteId\",\"tipoServicio\",\"descripcion\",\"presupuesto\",\"fechaEntrega\"] - Insertar pedido");
        System.out.println("  ESTPED[\"pedidoId\",\"nuevoEstado\"] - Actualizar estado de pedido");
        System.out.println("  BUSPED[\"id\"] - Buscar pedido");
        System.out.println();
        
        System.out.println("CU4 - GESTIÓN DE INVENTARIO:");
        System.out.println("  LISINV[\"*\"] - Listar inventario");
        System.out.println("  INSINV[\"nombre\",\"unidadMedida\",\"stockInicial\"] - Insertar ítem");
        System.out.println("  INGRES[\"itemId\",\"cantidad\",\"costoUnitario\",\"usuarioId\"] - Registrar ingreso");
        System.out.println("  SALIDA[\"itemId\",\"pedidoId\",\"cantidad\",\"usuarioId\"] - Registrar salida");
        System.out.println();
        
        System.out.println("CU5 - GESTIÓN DE PROMOCIONES:");
        System.out.println("  LISPRO[\"*\"] - Listar promociones");
        System.out.println("  INSPRO[\"codigo\",\"descripcion\",\"tipo\",\"valor\",\"fechaInicio\",\"fechaFin\"] - Insertar promoción");
        System.out.println();
        
        System.out.println("CU6 - GESTIÓN DE RESEÑAS:");
        System.out.println("  LISRES[\"*\"] - Listar reseñas publicadas");
        System.out.println("  INSRES[\"pedidoId\",\"clienteId\",\"calificacion\",\"comentario\"] - Insertar reseña");
        System.out.println("  APRRES[\"resenaId\"] - Aprobar reseña");
        System.out.println();
        
        System.out.println("CU7 - GESTIÓN DE PAGOS:");
        System.out.println("  LISPAG[\"pedidoId\"] - Listar pagos de un pedido");
        System.out.println("  INSPAG[\"pedidoId\",\"monto\",\"metodoPago\",\"confirmadoPorId\"] - Registrar pago");
        System.out.println();
        
        System.out.println("CU2 - GESTIÓN DE PORTAFOLIO:");
        System.out.println("  LISPOR[\"*\"] - Listar portafolio");
        System.out.println("  INSPOR[\"titulo\",\"descripcion\",\"imgPrincipal\",\"imgAntes\",\"imgDespues\"] - Insertar ítem");
        System.out.println();
        
        System.out.println("CU8 - REPORTES Y ESTADÍSTICAS:");
        System.out.println("  REPREN[\"fechaInicio\",\"fechaFin\"] - Reporte de rentabilidad");
        System.out.println("  DASHB[\"*\"] - Dashboard de pedidos");
        System.out.println();
        
        System.out.println("═════════════════════════════════════════════════════════════════");
        
        // Estadísticas del sistema
        long totalUsuarios = usuarioService.contarUsuarios();
        System.out.println();
        System.out.println("Total de usuarios en la base de datos: " + totalUsuarios);
        System.out.println();
        System.out.println("El sistema está ejecutándose y monitoreando correos cada 30 segundos...");
        System.out.println("═════════════════════════════════════════════════════════════════");
        
        // Procesar correos inmediatamente al iniciar
        emailMonitoringService.processEmailsManually();
    }
}

