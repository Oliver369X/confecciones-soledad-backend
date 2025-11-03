package com.confecciones.soledad.repository;

import com.confecciones.soledad.model.Pago;
import com.confecciones.soledad.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {
    
    List<Pago> findByPedido(Pedido pedido);
    
    @Query("SELECT SUM(p.monto) FROM Pago p WHERE p.pedido = :pedido")
    BigDecimal calcularTotalPagadoPorPedido(@Param("pedido") Pedido pedido);
    
    @Query("SELECT SUM(p.monto) FROM Pago p WHERE p.fechaPago BETWEEN :fechaInicio AND :fechaFin")
    BigDecimal calcularIngresosPorPeriodo(@Param("fechaInicio") LocalDateTime fechaInicio, 
                                          @Param("fechaFin") LocalDateTime fechaFin);
}

