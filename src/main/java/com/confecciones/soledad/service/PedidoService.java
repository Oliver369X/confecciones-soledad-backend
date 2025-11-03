package com.confecciones.soledad.service;

import com.confecciones.soledad.model.Pedido;
import com.confecciones.soledad.model.Usuario;
import com.confecciones.soledad.repository.PedidoRepository;
import com.confecciones.soledad.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * CU3: Gestión de Pedidos
 * Servicio para gestionar el ciclo de vida completo de pedidos
 */
@Service
@RequiredArgsConstructor
public class PedidoService {
    
    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;
    
    @Transactional
    public Pedido crearPedido(Long clienteId, Pedido.TipoServicio tipoServicio, 
                              String descripcion, BigDecimal presupuesto, LocalDate fechaEntrega) {
        Usuario cliente = usuarioRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));
        
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setTipoServicio(tipoServicio);
        pedido.setDescripcionPrenda(descripcion);
        pedido.setPresupuestoTotal(presupuesto);
        pedido.setFechaEntregaEstimada(fechaEntrega);
        pedido.setEstado(Pedido.Estado.PENDIENTE_PRESUPUESTO);
        
        return pedidoRepository.save(pedido);
    }
    
    @Transactional
    public Pedido actualizarEstado(Long pedidoId, Pedido.Estado nuevoEstado) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        
        pedido.setEstado(nuevoEstado);
        
        if (nuevoEstado == Pedido.Estado.ENTREGADO) {
            pedido.setFechaEntregado(LocalDateTime.now());
        }
        
        return pedidoRepository.save(pedido);
    }
    
    @Transactional
    public Pedido asignarAyudante(Long pedidoId, Long ayudanteId) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        
        Usuario ayudante = usuarioRepository.findById(ayudanteId)
                .orElseThrow(() -> new IllegalArgumentException("Ayudante no encontrado"));
        
        if (ayudante.getRol() != Usuario.Rol.AYUDANTE) {
            throw new IllegalArgumentException("El usuario no es un ayudante");
        }
        
        pedido.setAyudante(ayudante);
        return pedidoRepository.save(pedido);
    }
    
    public List<Pedido> listarTodosLosPedidos() {
        return pedidoRepository.findAll();
    }
    
    public List<Pedido> listarPedidosPorCliente(Long clienteId) {
        Usuario cliente = usuarioRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));
        return pedidoRepository.findByCliente(cliente);
    }
    
    public List<Pedido> listarPedidosPorEstado(Pedido.Estado estado) {
        return pedidoRepository.findByEstado(estado);
    }
    
    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
    }
    
    public long contarPedidos() {
        return pedidoRepository.count();
    }
}

