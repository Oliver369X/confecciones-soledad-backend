package com.confecciones.soledad.repository;

import com.confecciones.soledad.model.Pedido;
import com.confecciones.soledad.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    
    List<Pedido> findByCliente(Usuario cliente);
    
    List<Pedido> findByAyudante(Usuario ayudante);
    
    List<Pedido> findByEstado(Pedido.Estado estado);
    
    List<Pedido> findByTipoServicio(Pedido.TipoServicio tipoServicio);
    
    @Query("SELECT p FROM Pedido p WHERE p.fechaSolicitud BETWEEN :fechaInicio AND :fechaFin")
    List<Pedido> findPedidosPorPeriodo(@Param("fechaInicio") LocalDateTime fechaInicio, 
                                        @Param("fechaFin") LocalDateTime fechaFin);
    
    @Query("SELECT COUNT(p) FROM Pedido p WHERE p.estado = :estado")
    Long countByEstado(@Param("estado") Pedido.Estado estado);
}

