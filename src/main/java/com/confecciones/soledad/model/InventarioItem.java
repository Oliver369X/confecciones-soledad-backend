package com.confecciones.soledad.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Entity
@Table(name = "inventario_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventarioItem {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Long itemId;
    
    @Column(name = "nombre", nullable = false)
    private String nombre;
    
    @Column(name = "stock_actual", nullable = false, precision = 10, scale = 2)
    private BigDecimal stockActual = BigDecimal.ZERO.setScale(2);
    
    @Column(name = "unidad_medida", nullable = false)
    private String unidadMedida;
    
    @Column(name = "costo_promedio_ponderado", nullable = false, precision = 10, scale = 2)
    private BigDecimal costoPromedioPonderado = BigDecimal.ZERO.setScale(2);
    
    public void actualizarStockYCosto(BigDecimal cantidad, BigDecimal costoUnitario, boolean esIngreso) {
        if (esIngreso) {
            // Calcular nuevo costo promedio ponderado
            BigDecimal valorStockActual = stockActual.multiply(costoPromedioPonderado);
            BigDecimal valorNuevoIngreso = cantidad.multiply(costoUnitario);
            BigDecimal nuevoStock = stockActual.add(cantidad);
            
            if (nuevoStock.compareTo(BigDecimal.ZERO) > 0) {
                costoPromedioPonderado = valorStockActual.add(valorNuevoIngreso)
                    .divide(nuevoStock, 2, RoundingMode.HALF_UP);
            }
            stockActual = nuevoStock.setScale(2, RoundingMode.HALF_UP);
        } else {
            // Salida (uso en pedido)
            stockActual = stockActual.subtract(cantidad).setScale(2, RoundingMode.HALF_UP);
        }
    }
}

