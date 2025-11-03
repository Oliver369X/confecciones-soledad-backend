package com.confecciones.soledad.service;

import com.confecciones.soledad.model.Pago;
import com.confecciones.soledad.model.Pedido;
import com.confecciones.soledad.model.Usuario;
import com.confecciones.soledad.repository.PagoRepository;
import com.confecciones.soledad.repository.PedidoRepository;
import com.confecciones.soledad.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * CU7: Gestión de Pagos
 * Servicio para registrar pagos de los clientes
 */
@Service
@RequiredArgsConstructor
public class PagoService {
    
    private final PagoRepository pagoRepository;
    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;
    
    @Transactional
    public Pago registrarPago(Long pedidoId, BigDecimal monto, String metodoPago, Long confirmadoPorId) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        
        if (pedido.getEstado() == Pedido.Estado.CANCELADO) {
            throw new IllegalArgumentException("No se puede registrar pago en un pedido cancelado");
        }
        
        Usuario confirmadoPor = usuarioRepository.findById(confirmadoPorId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        
        // Validar que el monto no exceda el saldo pendiente
        BigDecimal totalFinal = pedido.calcularTotalFinal();
        BigDecimal totalPagado = calcularTotalPagado(pedidoId);
        BigDecimal saldoPendiente = totalFinal.subtract(totalPagado);
        
        if (monto.compareTo(saldoPendiente) > 0) {
            throw new IllegalArgumentException("El monto del pago excede el saldo pendiente");
        }
        
        Pago pago = new Pago();
        pago.setPedido(pedido);
        pago.setMonto(monto);
        pago.setMetodoPago(metodoPago);
        pago.setConfirmadoPor(confirmadoPor);
        
        return pagoRepository.save(pago);
    }
    
    public List<Pago> listarPagosPorPedido(Long pedidoId) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        return pagoRepository.findByPedido(pedido);
    }
    
    public BigDecimal calcularTotalPagado(Long pedidoId) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        
        BigDecimal total = pagoRepository.calcularTotalPagadoPorPedido(pedido);
        return total != null ? total : BigDecimal.ZERO;
    }
    
    public BigDecimal calcularIngresosPorPeriodo(LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        BigDecimal ingresos = pagoRepository.calcularIngresosPorPeriodo(fechaInicio, fechaFin);
        return ingresos != null ? ingresos : BigDecimal.ZERO;
    }
}

