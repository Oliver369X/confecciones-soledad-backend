package com.confecciones.soledad.repository;

import com.confecciones.soledad.model.PortafolioItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PortafolioItemRepository extends JpaRepository<PortafolioItem, Long> {
    
    List<PortafolioItem> findByPublicado(Boolean publicado);
    
    List<PortafolioItem> findByPublicadoOrderByPortafolioIdDesc(Boolean publicado);
}

