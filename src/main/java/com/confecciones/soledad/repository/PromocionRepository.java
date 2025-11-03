package com.confecciones.soledad.repository;

import com.confecciones.soledad.model.Promocion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PromocionRepository extends JpaRepository<Promocion, Long> {
    
    Optional<Promocion> findByCodigo(String codigo);
    
    List<Promocion> findByActiva(Boolean activa);
    
    @Query("SELECT p FROM Promocion p WHERE p.activa = true AND p.fechaInicio <= :fecha AND p.fechaFin >= :fecha")
    List<Promocion> findPromocionesVigentes(LocalDate fecha);
    
    boolean existsByCodigo(String codigo);
}

