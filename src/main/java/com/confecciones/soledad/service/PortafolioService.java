package com.confecciones.soledad.service;

import com.confecciones.soledad.model.PortafolioItem;
import com.confecciones.soledad.repository.PortafolioItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * CU2: Gestión de Portafolio
 * Servicio para administrar galería de trabajos
 */
@Service
@RequiredArgsConstructor
public class PortafolioService {
    
    private final PortafolioItemRepository portafolioItemRepository;
    
    @Transactional
    public PortafolioItem crearItem(String titulo, String descripcion, 
                                    String imagenPrincipal, String imagenAntes, String imagenDespues) {
        PortafolioItem item = new PortafolioItem();
        item.setTitulo(titulo);
        item.setDescripcion(descripcion);
        item.setImagenUrlPrincipal(imagenPrincipal);
        item.setImagenUrlAntes(imagenAntes);
        item.setImagenUrlDespues(imagenDespues);
        item.setPublicado(true);
        
        return portafolioItemRepository.save(item);
    }
    
    @Transactional
    public PortafolioItem actualizarItem(Long id, PortafolioItem itemActualizado) {
        PortafolioItem item = portafolioItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ítem de portafolio no encontrado"));
        
        item.setTitulo(itemActualizado.getTitulo());
        item.setDescripcion(itemActualizado.getDescripcion());
        item.setImagenUrlPrincipal(itemActualizado.getImagenUrlPrincipal());
        item.setImagenUrlAntes(itemActualizado.getImagenUrlAntes());
        item.setImagenUrlDespues(itemActualizado.getImagenUrlDespues());
        
        return portafolioItemRepository.save(item);
    }
    
    @Transactional
    public void eliminarItem(Long id) {
        if (!portafolioItemRepository.existsById(id)) {
            throw new IllegalArgumentException("Ítem de portafolio no encontrado");
        }
        portafolioItemRepository.deleteById(id);
    }
    
    @Transactional
    public PortafolioItem publicarOcultar(Long id, Boolean publicado) {
        PortafolioItem item = portafolioItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Ítem de portafolio no encontrado"));
        
        item.setPublicado(publicado);
        return portafolioItemRepository.save(item);
    }
    
    public List<PortafolioItem> listarItemsPublicados() {
        return portafolioItemRepository.findByPublicadoOrderByPortafolioIdDesc(true);
    }
    
    public List<PortafolioItem> listarTodosLosItems() {
        return portafolioItemRepository.findAll();
    }
}

