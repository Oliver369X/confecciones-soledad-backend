package com.confecciones.soledad.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "portafolio_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PortafolioItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "portafolio_id")
    private Long portafolioId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;
    
    @Column(name = "titulo", nullable = false)
    private String titulo;
    
    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;
    
    @Column(name = "imagen_url_principal", nullable = false)
    private String imagenUrlPrincipal;
    
    @Column(name = "imagen_url_antes")
    private String imagenUrlAntes;
    
    @Column(name = "imagen_url_despues")
    private String imagenUrlDespues;
    
    @Column(name = "publicado")
    private Boolean publicado = true;
}

