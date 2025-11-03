package com.confecciones.soledad.email;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * Cliente POP3 para recibir correos electrónicos
 */
@Slf4j
@Component
public class ClientPOP {
    
    @Value("${mail.pop3.host}")
    private String pop3Host;
    
    @Value("${mail.pop3.port}")
    private int pop3Port;
    
    @Value("${mail.pop3.username}")
    private String username;
    
    @Value("${mail.pop3.password}")
    private String password;
    
    public static class EmailData {
        public String subject;
        public String senderEmail;
        public int messageNumber;
        
        public EmailData(String subject, String senderEmail, int messageNumber) {
            this.subject = subject;
            this.senderEmail = senderEmail;
            this.messageNumber = messageNumber;
        }
    }
    
    public List<EmailData> getUnreadEmails() {
        List<EmailData> emails = new ArrayList<>();
        Store store = null;
        Folder folder = null;
        
        try {
            Properties props = new Properties();
            props.put("mail.pop3.host", pop3Host);
            props.put("mail.pop3.port", String.valueOf(pop3Port));
            props.put("mail.pop3.starttls.enable", "false");
            
            Session session = Session.getInstance(props);
            store = session.getStore("pop3");
            store.connect(pop3Host, username, password);
            
            folder = store.getFolder("INBOX");
            folder.open(Folder.READ_WRITE);
            
            Message[] messages = folder.getMessages();
            log.info("Total de mensajes en INBOX: {}", messages.length);
            
            for (int i = 0; i < messages.length; i++) {
                Message message = messages[i];
                
                // Obtener asunto
                String subject = message.getSubject();
                if (subject == null) {
                    subject = "";
                }
                
                // Obtener remitente
                String senderEmail = "";
                Address[] fromAddresses = message.getFrom();
                if (fromAddresses != null && fromAddresses.length > 0) {
                    InternetAddress address = (InternetAddress) fromAddresses[0];
                    senderEmail = address.getAddress();
                }
                
                log.info("Email #{}: De: {}, Asunto: {}", i + 1, senderEmail, subject);
                
                emails.add(new EmailData(subject, senderEmail, i + 1));
            }
            
        } catch (MessagingException e) {
            log.error("Error al leer correos: {}", e.getMessage(), e);
        } finally {
            try {
                if (folder != null && folder.isOpen()) {
                    folder.close(false);
                }
                if (store != null) {
                    store.close();
                }
            } catch (MessagingException e) {
                log.error("Error al cerrar conexión: {}", e.getMessage());
            }
        }
        
        return emails;
    }
    
    public void deleteMessage(int messageNumber) {
        Store store = null;
        Folder folder = null;
        
        try {
            Properties props = new Properties();
            props.put("mail.pop3.host", pop3Host);
            props.put("mail.pop3.port", String.valueOf(pop3Port));
            props.put("mail.pop3.starttls.enable", "false");
            
            Session session = Session.getInstance(props);
            store = session.getStore("pop3");
            store.connect(pop3Host, username, password);
            
            folder = store.getFolder("INBOX");
            folder.open(Folder.READ_WRITE);
            
            Message[] messages = folder.getMessages();
            if (messageNumber > 0 && messageNumber <= messages.length) {
                Message message = messages[messageNumber - 1];
                message.setFlag(Flags.Flag.DELETED, true);
                log.info("Mensaje #{} marcado para eliminación", messageNumber);
            }
            
        } catch (MessagingException e) {
            log.error("Error al eliminar mensaje: {}", e.getMessage(), e);
        } finally {
            try {
                if (folder != null && folder.isOpen()) {
                    folder.close(true); // true para aplicar los cambios (eliminar mensajes)
                }
                if (store != null) {
                    store.close();
                }
            } catch (MessagingException e) {
                log.error("Error al cerrar conexión: {}", e.getMessage());
            }
        }
    }
    
    public int getEmailCount() {
        Store store = null;
        Folder folder = null;
        
        try {
            Properties props = new Properties();
            props.put("mail.pop3.host", pop3Host);
            props.put("mail.pop3.port", String.valueOf(pop3Port));
            
            Session session = Session.getInstance(props);
            store = session.getStore("pop3");
            store.connect(pop3Host, username, password);
            
            folder = store.getFolder("INBOX");
            folder.open(Folder.READ_ONLY);
            
            return folder.getMessageCount();
            
        } catch (MessagingException e) {
            log.error("Error al contar mensajes: {}", e.getMessage());
            return 0;
        } finally {
            try {
                if (folder != null && folder.isOpen()) {
                    folder.close(false);
                }
                if (store != null) {
                    store.close();
                }
            } catch (MessagingException e) {
                log.error("Error al cerrar conexión: {}", e.getMessage());
            }
        }
    }
}

