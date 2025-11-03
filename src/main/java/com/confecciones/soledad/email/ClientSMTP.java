package com.confecciones.soledad.email;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

/**
 * Cliente SMTP para enviar correos electrónicos
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ClientSMTP {
    
    private final JavaMailSender mailSender;
    
    @Value("${spring.mail.username}")
    private String fromEmail;
    
    public boolean sendEmail(String toEmail, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Re: " + subject);
            message.setText(body);
            
            mailSender.send(message);
            log.info("Correo enviado exitosamente a: {}", toEmail);
            return true;
            
        } catch (Exception e) {
            log.error("Error al enviar correo a {}: {}", toEmail, e.getMessage(), e);
            return false;
        }
    }
    
    public boolean sendReply(String toEmail, String originalSubject, String responseBody) {
        return sendEmail(toEmail, originalSubject, responseBody);
    }
}

