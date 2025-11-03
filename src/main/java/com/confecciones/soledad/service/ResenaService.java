package com.confecciones.soledad.service;

import com.confecciones.soledad.model.Pedido;
import com.confecciones.soledad.model.Resena;
import com.confecciones.soledad.model.Usuario;
import com.confecciones.soledad.repository.PedidoRepository;
import com.confecciones.soledad.repository.ResenaRepository;
import com.confecciones.soledad.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * CU6: Gestión de Reseñas
 * Servicio para gestionar opiniones de clientes
 */
@Service
@RequiredArgsConstructor
public class ResenaService {
    
    private final ResenaRepository resenaRepository;
    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;
    
    @Transactional
    public Resena crearResena(Long pedidoId, Long clienteId, Integer calificacion, String comentario) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        
        Usuario cliente = usuarioRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));
        
        if (pedido.getEstado() != Pedido.Estado.ENTREGADO) {
            throw new IllegalArgumentException("Solo se puede reseñar pedidos entregados");
        }
        
        if (resenaRepository.existsByPedido(pedido)) {
            throw new IllegalArgumentException("Este pedido ya tiene una reseña");
        }
        
        Resena resena = new Resena();
        resena.setPedido(pedido);
        resena.setCliente(cliente);
        resena.setCalificacion(calificacion);
        resena.setComentario(comentario);
        resena.setPublicada(false); // Por defecto no publicada, espera aprobación
        
        if (!resena.esCalificacionValida()) {
            throw new IllegalArgumentException("La calificación debe estar entre 1 y 5");
        }
        
        return resenaRepository.save(resena);
    }
    
    @Transactional
    public Resena aprobarResena(Long resenaId) {
        Resena resena = resenaRepository.findById(resenaId)
                .orElseThrow(() -> new IllegalArgumentException("Reseña no encontrada"));
        
        resena.setPublicada(true);
        return resenaRepository.save(resena);
    }
    
    @Transactional
    public Resena ocultarResena(Long resenaId) {
        Resena resena = resenaRepository.findById(resenaId)
                .orElseThrow(() -> new IllegalArgumentException("Reseña no encontrada"));
        
        resena.setPublicada(false);
        return resenaRepository.save(resena);
    }
    
    public List<Resena> listarResenasPendientes() {
        return resenaRepository.findByPublicada(false);
    }
    
    public List<Resena> listarResenasPublicadas() {
        return resenaRepository.findByPublicada(true);
    }
    
    public Double calcularCalificacionPromedio() {
        Double promedio = resenaRepository.calcularCalificacionPromedio();
        return promedio != null ? promedio : 0.0;
    }
}

