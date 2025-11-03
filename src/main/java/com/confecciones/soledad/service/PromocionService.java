package com.confecciones.soledad.service;

import com.confecciones.soledad.model.Promocion;
import com.confecciones.soledad.repository.PromocionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * CU5: Gestión de Promociones
 * Servicio para crear y administrar descuentos
 */
@Service
@RequiredArgsConstructor
public class PromocionService {
    
    private final PromocionRepository promocionRepository;
    
    @Transactional
    public Promocion crearPromocion(String codigo, String descripcion, 
                                    Promocion.TipoDescuento tipo, BigDecimal valor,
                                    LocalDate fechaInicio, LocalDate fechaFin) {
        if (promocionRepository.existsByCodigo(codigo)) {
            throw new IllegalArgumentException("El código de promoción ya existe");
        }
        
        Promocion promocion = new Promocion();
        promocion.setCodigo(codigo);
        promocion.setDescripcion(descripcion);
        promocion.setTipoDescuento(tipo);
        promocion.setValorDescuento(valor);
        promocion.setFechaInicio(fechaInicio);
        promocion.setFechaFin(fechaFin);
        promocion.setActiva(true);
        
        return promocionRepository.save(promocion);
    }
    
    @Transactional
    public Promocion actualizarPromocion(Long id, Promocion promocionActualizada) {
        Promocion promocion = promocionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Promoción no encontrada"));
        
        promocion.setDescripcion(promocionActualizada.getDescripcion());
        promocion.setTipoDescuento(promocionActualizada.getTipoDescuento());
        promocion.setValorDescuento(promocionActualizada.getValorDescuento());
        promocion.setFechaInicio(promocionActualizada.getFechaInicio());
        promocion.setFechaFin(promocionActualizada.getFechaFin());
        
        return promocionRepository.save(promocion);
    }
    
    @Transactional
    public Promocion activarDesactivar(Long id, Boolean activa) {
        Promocion promocion = promocionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Promoción no encontrada"));
        
        promocion.setActiva(activa);
        return promocionRepository.save(promocion);
    }
    
    public List<Promocion> listarTodasLasPromociones() {
        return promocionRepository.findAll();
    }
    
    public List<Promocion> listarPromocionesVigentes() {
        return promocionRepository.findPromocionesVigentes(LocalDate.now());
    }
    
    public Promocion buscarPorCodigo(String codigo) {
        return promocionRepository.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("Promoción no encontrada"));
    }
}

