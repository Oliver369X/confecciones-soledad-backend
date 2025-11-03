package com.confecciones.soledad.config;

import com.confecciones.soledad.email.ClientPOP;
import com.confecciones.soledad.email.ClientSMTP;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

import java.util.ArrayList;

/**
 * Configuración de test que mockea los servicios de correo
 */
@TestConfiguration
public class TestConfig {
    
    @Bean
    @Primary
    public ClientPOP clientPOP() {
        ClientPOP mock = Mockito.mock(ClientPOP.class);
        Mockito.when(mock.getUnreadEmails()).thenReturn(new ArrayList<>());
        Mockito.when(mock.getEmailCount()).thenReturn(0);
        return mock;
    }
    
    @Bean
    @Primary
    public ClientSMTP clientSMTP() {
        ClientSMTP mock = Mockito.mock(ClientSMTP.class);
        Mockito.when(mock.sendEmail(Mockito.anyString(), Mockito.anyString(), Mockito.anyString())).thenReturn(true);
        Mockito.when(mock.sendReply(Mockito.anyString(), Mockito.anyString(), Mockito.anyString())).thenReturn(true);
        return mock;
    }
}

