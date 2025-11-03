package com.confecciones.soledad.service;

import com.confecciones.soledad.config.TestConfig;
import com.confecciones.soledad.model.Usuario;
import com.confecciones.soledad.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Import(TestConfig.class)
@Transactional
class UsuarioServiceTest {
    
    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @BeforeEach
    void setUp() {
        usuarioRepository.deleteAll();
    }
    
    @Test
    void testCrearUsuario() {
        // Arrange
        Usuario usuario = new Usuario();
        usuario.setNombreCompleto("Test Usuario");
        usuario.setEmail("test@example.com");
        usuario.setRol(Usuario.Rol.CLIENTE);
        usuario.setTelefono("71234567");
        
        // Act
        Usuario resultado = usuarioService.crearUsuario(usuario);
        
        // Assert
        assertNotNull(resultado.getUsuarioId());
        assertEquals("Test Usuario", resultado.getNombreCompleto());
        assertEquals("test@example.com", resultado.getEmail());
    }
    
    @Test
    void testCrearUsuarioDuplicado() {
        // Arrange
        Usuario usuario1 = new Usuario();
        usuario1.setNombreCompleto("Usuario 1");
        usuario1.setEmail("duplicado@example.com");
        usuario1.setRol(Usuario.Rol.CLIENTE);
        usuarioService.crearUsuario(usuario1);
        
        Usuario usuario2 = new Usuario();
        usuario2.setNombreCompleto("Usuario 2");
        usuario2.setEmail("duplicado@example.com");
        usuario2.setRol(Usuario.Rol.CLIENTE);
        
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            usuarioService.crearUsuario(usuario2);
        });
    }
    
    @Test
    void testListarUsuarios() {
        // Arrange
        Usuario usuario1 = new Usuario();
        usuario1.setNombreCompleto("Usuario 1");
        usuario1.setEmail("user1@example.com");
        usuario1.setRol(Usuario.Rol.CLIENTE);
        usuarioService.crearUsuario(usuario1);
        
        Usuario usuario2 = new Usuario();
        usuario2.setNombreCompleto("Usuario 2");
        usuario2.setEmail("user2@example.com");
        usuario2.setRol(Usuario.Rol.AYUDANTE);
        usuarioService.crearUsuario(usuario2);
        
        // Act
        List<Usuario> usuarios = usuarioService.listarTodosLosUsuarios();
        
        // Assert
        assertEquals(2, usuarios.size());
    }
    
    @Test
    void testActualizarUsuario() {
        // Arrange
        Usuario usuario = new Usuario();
        usuario.setNombreCompleto("Usuario Original");
        usuario.setEmail("original@example.com");
        usuario.setRol(Usuario.Rol.CLIENTE);
        usuario.setTelefono("71234567");
        Usuario creado = usuarioService.crearUsuario(usuario);
        
        // Act
        Usuario actualizado = new Usuario();
        actualizado.setNombreCompleto("Usuario Actualizado");
        actualizado.setEmail("actualizado@example.com");
        actualizado.setRol(Usuario.Rol.PROPIETARIO);
        actualizado.setTelefono("72345678");
        
        Usuario resultado = usuarioService.actualizarUsuario(creado.getUsuarioId(), actualizado);
        
        // Assert
        assertEquals("Usuario Actualizado", resultado.getNombreCompleto());
        assertEquals("actualizado@example.com", resultado.getEmail());
    }
    
    @Test
    void testEliminarUsuario() {
        // Arrange
        Usuario usuario = new Usuario();
        usuario.setNombreCompleto("Usuario a Eliminar");
        usuario.setEmail("eliminar@example.com");
        usuario.setRol(Usuario.Rol.CLIENTE);
        Usuario creado = usuarioService.crearUsuario(usuario);
        
        // Act
        usuarioService.eliminarUsuario(creado.getUsuarioId());
        
        // Assert
        assertFalse(usuarioRepository.existsById(creado.getUsuarioId()));
    }
}

