package com.confecciones.soledad.service;

import com.confecciones.soledad.email.ClientPOP;
import com.confecciones.soledad.email.ClientSMTP;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio que monitorea correos entrantes y procesa comandos
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EmailMonitoringService {
    
    private final ClientPOP clientPOP;
    private final ClientSMTP clientSMTP;
    private final CommandProcessor commandProcessor;
    
    @Scheduled(fixedDelayString = "${email.monitoring.interval:30000}")
    public void monitorEmails() {
        try {
            log.info("Iniciando monitoreo de correos...");
            
            List<ClientPOP.EmailData> emails = clientPOP.getUnreadEmails();
            
            if (emails.isEmpty()) {
                log.info("No hay correos nuevos.");
                return;
            }
            
            log.info("Se encontraron {} correos nuevos", emails.size());
            
            for (ClientPOP.EmailData email : emails) {
                processEmail(email);
            }
            
        } catch (Exception e) {
            log.error("Error en el monitoreo de correos: {}", e.getMessage(), e);
        }
    }
    
    private void processEmail(ClientPOP.EmailData email) {
        try {
            log.info("Procesando email de: {} con asunto: {}", email.senderEmail, email.subject);
            
            // Procesar el comando
            String response = commandProcessor.processCommand(email.subject);
            
            // Enviar respuesta
            boolean sent = clientSMTP.sendReply(email.senderEmail, email.subject, response);
            
            if (sent) {
                log.info("Respuesta enviada exitosamente a: {}", email.senderEmail);
                // Eliminar el mensaje procesado
                clientPOP.deleteMessage(email.messageNumber);
            } else {
                log.error("No se pudo enviar la respuesta a: {}", email.senderEmail);
            }
            
        } catch (Exception e) {
            log.error("Error procesando email: {}", e.getMessage(), e);
            
            // Intentar enviar un correo de error
            String errorMessage = "Error al procesar su comando: " + e.getMessage();
            clientSMTP.sendReply(email.senderEmail, email.subject, errorMessage);
        }
    }
    
    public void processEmailsManually() {
        log.info("Procesamiento manual de correos iniciado...");
        monitorEmails();
    }
}

