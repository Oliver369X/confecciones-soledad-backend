package com.confecciones.soledad.repository;

import com.confecciones.soledad.model.InventarioItem;
import com.confecciones.soledad.model.MovimientoInventario;
import com.confecciones.soledad.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovimientoInventarioRepository extends JpaRepository<MovimientoInventario, Long> {
    
    List<MovimientoInventario> findByItem(InventarioItem item);
    
    List<MovimientoInventario> findByPedido(Pedido pedido);
    
    List<MovimientoInventario> findByTipo(MovimientoInventario.TipoMovimiento tipo);
}

