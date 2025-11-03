package com.confecciones.soledad.repository;

import com.confecciones.soledad.model.InventarioItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface InventarioItemRepository extends JpaRepository<InventarioItem, Long> {
    
    Optional<InventarioItem> findByNombre(String nombre);
    
    @Query("SELECT i FROM InventarioItem i WHERE i.stockActual < :minimoStock")
    List<InventarioItem> findItemsBajoStock(BigDecimal minimoStock);
    
    boolean existsByNombre(String nombre);
}

