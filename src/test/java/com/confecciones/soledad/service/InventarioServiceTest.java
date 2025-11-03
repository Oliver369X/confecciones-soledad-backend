package com.confecciones.soledad.service;

import com.confecciones.soledad.config.TestConfig;
import com.confecciones.soledad.model.InventarioItem;
import com.confecciones.soledad.model.MovimientoInventario;
import com.confecciones.soledad.model.Usuario;
import com.confecciones.soledad.repository.InventarioItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Import(TestConfig.class)
@Transactional
class InventarioServiceTest {
    
    @Autowired
    private InventarioService inventarioService;
    
    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private InventarioItemRepository inventarioItemRepository;
    
    private Usuario usuario;
    
    @BeforeEach
    void setUp() {
        inventarioItemRepository.deleteAll();
        
        usuario = new Usuario();
        usuario.setNombreCompleto("Usuario Test");
        usuario.setEmail("usuario@test.com");
        usuario.setRol(Usuario.Rol.PROPIETARIO);
        usuario = usuarioService.crearUsuario(usuario);
    }
    
    @Test
    void testCrearItem() {
        // Act
        InventarioItem item = inventarioService.crearItem(
                "Hilo Blanco",
                "metros",
                new BigDecimal("100.00")
        );
        
        // Assert
        assertNotNull(item.getItemId());
        assertEquals("Hilo Blanco", item.getNombre());
        assertEquals("metros", item.getUnidadMedida());
        assertEquals(new BigDecimal("100.00"), item.getStockActual());
    }
    
    @Test
    void testRegistrarIngreso() {
        // Arrange
        InventarioItem item = inventarioService.crearItem(
                "Cierre 20cm",
                "unidades",
                BigDecimal.ZERO
        );
        
        // Act
        MovimientoInventario movimiento = inventarioService.registrarIngreso(
                item.getItemId(),
                new BigDecimal("50"),
                new BigDecimal("2.50"),
                usuario.getUsuarioId()
        );
        
        // Assert
        assertNotNull(movimiento.getMovimientoId());
        assertEquals(MovimientoInventario.TipoMovimiento.INGRESO, movimiento.getTipo());
        
        // Verificar que el stock se actualizó
        InventarioItem itemActualizado = inventarioService.buscarPorId(item.getItemId());
        assertEquals(new BigDecimal("50.00").setScale(2), itemActualizado.getStockActual().setScale(2));
    }
    
    @Test
    void testRegistrarIngresoActualizaCostoPromedio() {
        // Arrange
        InventarioItem item = inventarioService.crearItem(
                "Tela Roja",
                "metros",
                BigDecimal.ZERO
        );
        
        // Primer ingreso
        inventarioService.registrarIngreso(
                item.getItemId(),
                new BigDecimal("10"),
                new BigDecimal("15.00"),
                usuario.getUsuarioId()
        );
        
        // Segundo ingreso con diferente precio
        inventarioService.registrarIngreso(
                item.getItemId(),
                new BigDecimal("10"),
                new BigDecimal("20.00"),
                usuario.getUsuarioId()
        );
        
        // Assert
        InventarioItem itemActualizado = inventarioService.buscarPorId(item.getItemId());
        assertEquals(new BigDecimal("20.00").setScale(2), itemActualizado.getStockActual().setScale(2));
        // El costo promedio debería ser (10*15 + 10*20) / 20 = 17.50
        assertEquals(new BigDecimal("17.50").setScale(2), itemActualizado.getCostoPromedioPonderado().setScale(2));
    }
}

