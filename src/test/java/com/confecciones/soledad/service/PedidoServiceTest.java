package com.confecciones.soledad.service;

import com.confecciones.soledad.config.TestConfig;
import com.confecciones.soledad.model.Pedido;
import com.confecciones.soledad.model.Usuario;
import com.confecciones.soledad.repository.PedidoRepository;
import com.confecciones.soledad.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Import(TestConfig.class)
@Transactional
class PedidoServiceTest {
    
    @Autowired
    private PedidoService pedidoService;
    
    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private PedidoRepository pedidoRepository;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    private Usuario cliente;
    
    @BeforeEach
    void setUp() {
        pedidoRepository.deleteAll();
        usuarioRepository.deleteAll();
        
        // Crear un cliente de prueba
        cliente = new Usuario();
        cliente.setNombreCompleto("Cliente Test");
        cliente.setEmail("cliente@test.com");
        cliente.setRol(Usuario.Rol.CLIENTE);
        cliente.setTelefono("71234567");
        cliente = usuarioService.crearUsuario(cliente);
    }
    
    @Test
    void testCrearPedido() {
        // Act
        Pedido pedido = pedidoService.crearPedido(
                cliente.getUsuarioId(),
                Pedido.TipoServicio.ARREGLO,
                "Arreglo de pantalón",
                new BigDecimal("50.00"),
                LocalDate.now().plusDays(7)
        );
        
        // Assert
        assertNotNull(pedido.getPedidoId());
        assertEquals(Pedido.Estado.PENDIENTE_PRESUPUESTO, pedido.getEstado());
        assertEquals("Arreglo de pantalón", pedido.getDescripcionPrenda());
        assertEquals(new BigDecimal("50.00"), pedido.getPresupuestoTotal());
    }
    
    @Test
    void testActualizarEstado() {
        // Arrange
        Pedido pedido = pedidoService.crearPedido(
                cliente.getUsuarioId(),
                Pedido.TipoServicio.CONFECCION,
                "Confección de vestido",
                new BigDecimal("200.00"),
                LocalDate.now().plusDays(14)
        );
        
        // Act
        Pedido actualizado = pedidoService.actualizarEstado(pedido.getPedidoId(), Pedido.Estado.APROBADO);
        
        // Assert
        assertEquals(Pedido.Estado.APROBADO, actualizado.getEstado());
    }
    
    @Test
    void testListarPedidosPorCliente() {
        // Arrange
        pedidoService.crearPedido(
                cliente.getUsuarioId(),
                Pedido.TipoServicio.ARREGLO,
                "Pedido 1",
                new BigDecimal("50.00"),
                LocalDate.now().plusDays(7)
        );
        
        pedidoService.crearPedido(
                cliente.getUsuarioId(),
                Pedido.TipoServicio.CONFECCION,
                "Pedido 2",
                new BigDecimal("100.00"),
                LocalDate.now().plusDays(14)
        );
        
        // Act
        List<Pedido> pedidos = pedidoService.listarPedidosPorCliente(cliente.getUsuarioId());
        
        // Assert
        assertEquals(2, pedidos.size());
    }
    
    @Test
    void testAsignarAyudante() {
        // Arrange
        Usuario ayudante = new Usuario();
        ayudante.setNombreCompleto("Ayudante Test");
        ayudante.setEmail("ayudante@test.com");
        ayudante.setRol(Usuario.Rol.AYUDANTE);
        ayudante.setTelefono("72345678");
        ayudante = usuarioService.crearUsuario(ayudante);
        
        Pedido pedido = pedidoService.crearPedido(
                cliente.getUsuarioId(),
                Pedido.TipoServicio.ARREGLO,
                "Pedido con ayudante",
                new BigDecimal("75.00"),
                LocalDate.now().plusDays(7)
        );
        
        // Act
        Pedido actualizado = pedidoService.asignarAyudante(pedido.getPedidoId(), ayudante.getUsuarioId());
        
        // Assert
        assertNotNull(actualizado.getAyudante());
        assertEquals(ayudante.getUsuarioId(), actualizado.getAyudante().getUsuarioId());
    }
}

