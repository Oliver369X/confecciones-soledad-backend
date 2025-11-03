package com.confecciones.soledad.service;

import com.confecciones.soledad.model.InventarioItem;
import com.confecciones.soledad.model.MovimientoInventario;
import com.confecciones.soledad.model.Pedido;
import com.confecciones.soledad.model.Usuario;
import com.confecciones.soledad.repository.InventarioItemRepository;
import com.confecciones.soledad.repository.MovimientoInventarioRepository;
import com.confecciones.soledad.repository.PedidoRepository;
import com.confecciones.soledad.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * CU4: Gestión de Inventarios
 * Servicio para controlar stock y costos de insumos
 */
@Service
@RequiredArgsConstructor
public class InventarioService {
    
    private final InventarioItemRepository inventarioItemRepository;
    private final MovimientoInventarioRepository movimientoInventarioRepository;
    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;
    
    @Transactional
    public InventarioItem crearItem(String nombre, String unidadMedida, BigDecimal stockInicial) {
        if (inventarioItemRepository.existsByNombre(nombre)) {
            throw new IllegalArgumentException("El ítem de inventario ya existe");
        }
        
        InventarioItem item = new InventarioItem();
        item.setNombre(nombre);
        item.setUnidadMedida(unidadMedida);
        item.setStockActual(stockInicial);
        
        return inventarioItemRepository.save(item);
    }
    
    @Transactional
    public MovimientoInventario registrarIngreso(Long itemId, BigDecimal cantidad, 
                                                  BigDecimal costoUnitario, Long usuarioId) {
        InventarioItem item = inventarioItemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Ítem de inventario no encontrado"));
        
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        
        // Actualizar stock y costo promedio ponderado
        item.actualizarStockYCosto(cantidad, costoUnitario, true);
        inventarioItemRepository.save(item);
        
        // Registrar movimiento
        MovimientoInventario movimiento = new MovimientoInventario();
        movimiento.setItem(item);
        movimiento.setTipo(MovimientoInventario.TipoMovimiento.INGRESO);
        movimiento.setCantidad(cantidad);
        movimiento.setCostoUnitarioIngreso(costoUnitario);
        movimiento.setUsuario(usuario);
        
        return movimientoInventarioRepository.save(movimiento);
    }
    
    @Transactional
    public MovimientoInventario registrarSalida(Long itemId, Long pedidoId, 
                                                 BigDecimal cantidad, Long usuarioId) {
        InventarioItem item = inventarioItemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Ítem de inventario no encontrado"));
        
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        
        if (item.getStockActual().compareTo(cantidad) < 0) {
            throw new IllegalArgumentException("Stock insuficiente");
        }
        
        // Calcular costo de materiales para este movimiento
        BigDecimal costoMateriales = item.getCostoPromedioPonderado().multiply(cantidad);
        
        // Actualizar stock
        item.actualizarStockYCosto(cantidad, BigDecimal.ZERO, false);
        inventarioItemRepository.save(item);
        
        // Actualizar costo de materiales del pedido
        BigDecimal costoActual = pedido.getCostoMaterialesTotal();
        pedido.setCostoMaterialesTotal(costoActual.add(costoMateriales));
        pedidoRepository.save(pedido);
        
        // Registrar movimiento
        MovimientoInventario movimiento = new MovimientoInventario();
        movimiento.setItem(item);
        movimiento.setPedido(pedido);
        movimiento.setTipo(MovimientoInventario.TipoMovimiento.SALIDA_PEDIDO);
        movimiento.setCantidad(cantidad);
        movimiento.setUsuario(usuario);
        
        return movimientoInventarioRepository.save(movimiento);
    }
    
    public List<InventarioItem> listarTodosLosItems() {
        return inventarioItemRepository.findAll();
    }
    
    public InventarioItem buscarPorId(Long id) {
        return inventarioItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ítem de inventario no encontrado"));
    }
    
    public List<MovimientoInventario> listarMovimientosPorPedido(Long pedidoId) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        return movimientoInventarioRepository.findByPedido(pedido);
    }
}

