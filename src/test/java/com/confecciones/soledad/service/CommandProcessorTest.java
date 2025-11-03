package com.confecciones.soledad.service;

import com.confecciones.soledad.config.TestConfig;
import com.confecciones.soledad.model.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Import(TestConfig.class)
@Transactional
class CommandProcessorTest {
    
    @Autowired
    private CommandProcessor commandProcessor;
    
    @Autowired
    private UsuarioService usuarioService;
    
    @BeforeEach
    void setUp() {
        // Crear un usuario de prueba
        Usuario usuario = new Usuario();
        usuario.setNombreCompleto("Test Usuario");
        usuario.setEmail("test@example.com");
        usuario.setRol(Usuario.Rol.CLIENTE);
        usuario.setTelefono("71234567");
        usuarioService.crearUsuario(usuario);
    }
    
    @Test
    void testListarUsuarios() {
        // Act
        String resultado = commandProcessor.processCommand("LISUSR[\"*\"]");
        
        // Assert
        assertTrue(resultado.contains("Listado de Usuarios"));
        assertTrue(resultado.contains("Test Usuario"));
    }
    
    @Test
    void testInsertarUsuario() {
        // Act
        String resultado = commandProcessor.processCommand("INSUSR[\"Nuevo Usuario\",\"nuevo@test.com\",\"CLIENTE\",\"72345678\"]");
        
        // Assert
        assertTrue(resultado.contains("Éxito"));
        assertTrue(resultado.contains("creado correctamente"));
    }
    
    @Test
    void testComandoInvalido() {
        // Act
        String resultado = commandProcessor.processCommand("COMANDO_INEXISTENTE[\"param\"]");
        
        // Assert
        assertTrue(resultado.contains("Error"));
        assertTrue(resultado.contains("no reconocido"));
    }
    
    @Test
    void testFormatoInvalido() {
        // Act
        String resultado = commandProcessor.processCommand("LISUSR sin formato");
        
        // Assert
        assertTrue(resultado.contains("Error"));
        assertTrue(resultado.contains("Formato de comando inválido"));
    }
    
    @Test
    void testParametrosInsuficientes() {
        // Act
        String resultado = commandProcessor.processCommand("INSUSR[\"solo_un_parametro\"]");
        
        // Assert
        assertTrue(resultado.contains("Error"));
        assertTrue(resultado.contains("Parámetros insuficientes"));
    }
}

