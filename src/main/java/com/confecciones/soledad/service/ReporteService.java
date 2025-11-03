package com.confecciones.soledad.service;

import com.confecciones.soledad.model.Pedido;
import com.confecciones.soledad.repository.PagoRepository;
import com.confecciones.soledad.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * CU8: Reportes y Estadísticas
 * Servicio para generar reportes financieros y operativos
 */
@Service
@RequiredArgsConstructor
public class ReporteService {
    
    private final PedidoRepository pedidoRepository;
    private final PagoRepository pagoRepository;
    
    public Map<String, Object> generarReporteRentabilidad(LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        // Obtener pedidos del período
        List<Pedido> pedidos = pedidoRepository.findPedidosPorPeriodo(fechaInicio, fechaFin);
        
        BigDecimal ingresosTotales = pagoRepository.calcularIngresosPorPeriodo(fechaInicio, fechaFin);
        if (ingresosTotales == null) ingresosTotales = BigDecimal.ZERO;
        
        BigDecimal costosMaterialesTotales = pedidos.stream()
                .map(Pedido::getCostoMaterialesTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        BigDecimal margenGanancia = ingresosTotales.subtract(costosMaterialesTotales);
        
        Map<String, Object> reporte = new HashMap<>();
        reporte.put("fechaInicio", fechaInicio);
        reporte.put("fechaFin", fechaFin);
        reporte.put("ingresosTotales", ingresosTotales);
        reporte.put("costosMaterialesTotales", costosMaterialesTotales);
        reporte.put("margenGanancia", margenGanancia);
        reporte.put("cantidadPedidos", pedidos.size());
        
        return reporte;
    }
    
    public Map<String, Long> generarDashboard() {
        Map<String, Long> dashboard = new HashMap<>();
        
        dashboard.put("pendientes", pedidoRepository.countByEstado(Pedido.Estado.PENDIENTE_PRESUPUESTO));
        dashboard.put("aprobados", pedidoRepository.countByEstado(Pedido.Estado.APROBADO));
        dashboard.put("enProceso", pedidoRepository.countByEstado(Pedido.Estado.EN_PROCESO));
        dashboard.put("listosEntrega", pedidoRepository.countByEstado(Pedido.Estado.LISTO_ENTREGA));
        dashboard.put("entregados", pedidoRepository.countByEstado(Pedido.Estado.ENTREGADO));
        dashboard.put("cancelados", pedidoRepository.countByEstado(Pedido.Estado.CANCELADO));
        
        return dashboard;
    }
    
    public BigDecimal calcularIngresosPorPeriodo(LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        BigDecimal ingresos = pagoRepository.calcularIngresosPorPeriodo(fechaInicio, fechaFin);
        return ingresos != null ? ingresos : BigDecimal.ZERO;
    }
}

