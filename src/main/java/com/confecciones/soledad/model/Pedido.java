package com.confecciones.soledad.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedidos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pedido_id")
    private Long pedidoId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Usuario cliente;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ayudante_id")
    private Usuario ayudante;
    
    @Column(name = "tipo_servicio", nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoServicio tipoServicio;
    
    @Column(name = "descripcion_prenda", nullable = false, columnDefinition = "TEXT")
    private String descripcionPrenda;
    
    @Column(name = "estado", nullable = false)
    @Enumerated(EnumType.STRING)
    private Estado estado = Estado.PENDIENTE_PRESUPUESTO;
    
    @Column(name = "fecha_solicitud")
    private LocalDateTime fechaSolicitud;
    
    @Column(name = "fecha_entrega_estimada")
    private LocalDate fechaEntregaEstimada;
    
    @Column(name = "fecha_entregado")
    private LocalDateTime fechaEntregado;
    
    @Column(name = "presupuesto_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal presupuestoTotal;
    
    @Column(name = "costo_materiales_total", precision = 10, scale = 2)
    private BigDecimal costoMaterialesTotal = BigDecimal.ZERO;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "promocion_id")
    private Promocion promocion;
    
    @Column(name = "monto_descuento", precision = 10, scale = 2)
    private BigDecimal montoDescuento = BigDecimal.ZERO;
    
    public enum TipoServicio {
        ARREGLO, CONFECCION
    }
    
    public enum Estado {
        PENDIENTE_PRESUPUESTO,
        APROBADO,
        EN_PROCESO,
        LISTO_ENTREGA,
        ENTREGADO,
        CANCELADO
    }
    
    @PrePersist
    protected void onCreate() {
        if (fechaSolicitud == null) {
            fechaSolicitud = LocalDateTime.now();
        }
    }
    
    public BigDecimal calcularTotalFinal() {
        return presupuestoTotal.subtract(montoDescuento);
    }
}

