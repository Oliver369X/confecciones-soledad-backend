package com.confecciones.soledad.repository;

import com.confecciones.soledad.model.Pedido;
import com.confecciones.soledad.model.Resena;
import com.confecciones.soledad.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResenaRepository extends JpaRepository<Resena, Long> {
    
    Optional<Resena> findByPedido(Pedido pedido);
    
    List<Resena> findByCliente(Usuario cliente);
    
    List<Resena> findByPublicada(Boolean publicada);
    
    @Query("SELECT AVG(r.calificacion) FROM Resena r WHERE r.publicada = true")
    Double calcularCalificacionPromedio();
    
    boolean existsByPedido(Pedido pedido);
}

