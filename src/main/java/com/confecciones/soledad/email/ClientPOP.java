package com.confecciones.soledad.email;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Cliente POP3 para recibir correos electrónicos usando sockets
 */
@Slf4j
@Component
public class ClientPOP {
    
    @Value("${mail.pop3.host:mail.tecnoweb.org.bo}")
    private String HOST;
    
    @Value("${mail.pop3.port:110}")
    private int PORT;
    
    @Value("${mail.pop3.username:grupo07sa@tecnoweb.org.bo}")
    private String USER;
    
    @Value("${mail.pop3.password:grup007grup007*}")
    private String PASSWORD;
    
    private Socket connection;
    private BufferedReader input;
    private DataOutputStream output;
    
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
    
    private void connect() throws Exception {
        connection = new Socket(HOST, PORT);
        input = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        output = new DataOutputStream(connection.getOutputStream());
        String response = input.readLine();
        log.debug("S: {}", response);
    }
    
    private void close() throws IOException {
        if (this.connection != null) this.connection.close();
        if (this.input != null) this.input.close();
        if (this.output != null) this.output.close();
    }
    
    private void login() throws IOException {
        // Extraer usuario sin el dominio para POP3
        String username = USER.contains("@") ? USER.substring(0, USER.indexOf("@")) : USER;
        
        sendCommand("USER " + username + "\r\n");
        sendCommand("PASS " + PASSWORD + "\r\n");
        log.info("Login exitoso para usuario: {}", username);
    }
    
    public List<EmailData> getUnreadEmails() {
        List<EmailData> emails = new ArrayList<>();
        
        try {
            log.info("Intentando conectar a POP3 - Host: {}, Puerto: {}, Usuario: {}", HOST, PORT, USER);
            
            connect();
            login();
            
            // Obtener número de mensajes
            String statResponse = sendCommand("STAT\r\n");
            int messageCount = extractMessageCount(statResponse);
            
            log.info("Número de mensajes: {}", messageCount);
            
            // Obtener información de cada mensaje
            for (int i = 1; i <= messageCount; i++) {
                String emailContent = sendCommand("RETR " + i + "\r\n");
                EmailInfo emailInfo = parseEmail(emailContent);
                
                if (emailInfo != null && emailInfo.subject != null) {
                    log.info("Email #{}: De: {}, Asunto: {}", i, emailInfo.from, emailInfo.subject);
                    emails.add(new EmailData(emailInfo.subject, emailInfo.from, i));
                }
            }
            
            sendCommand("QUIT\r\n");
            
        } catch (Exception e) {
            log.error("Error al leer correos: {}", e.getMessage(), e);
        } finally {
            try {
                close();
            } catch (IOException e) {
                log.error("Error al cerrar conexión: {}", e.getMessage());
            }
        }
        
        return emails;
    }
    
    public void deleteMessage(int messageNumber) {
        try {
            connect();
            login();
            
            sendCommand("DELE " + messageNumber + "\r\n");
            log.info("Mensaje #{} marcado para eliminación", messageNumber);
            
            sendCommand("QUIT\r\n");
            
        } catch (Exception e) {
            log.error("Error al eliminar mensaje: {}", e.getMessage(), e);
        } finally {
            try {
                close();
            } catch (IOException e) {
                log.error("Error al cerrar conexión: {}", e.getMessage());
            }
        }
    }
    
    public int getEmailCount() {
        try {
            connect();
            login();
            
            String statResponse = sendCommand("STAT\r\n");
            int count = extractMessageCount(statResponse);
            
            sendCommand("QUIT\r\n");
            
            return count;
            
        } catch (Exception e) {
            log.error("Error al contar mensajes: {}", e.getMessage());
            return 0;
        } finally {
            try {
                close();
            } catch (IOException e) {
                log.error("Error al cerrar conexión: {}", e.getMessage());
            }
        }
    }
    
    private String sendCommand(String command) throws IOException {
        this.output.writeBytes(command);
        
        if (command.startsWith("RETR") || command.startsWith("LIST")) {
            return readMultilineResponse(input);
        }
        
        return this.input.readLine();
    }
    
    private static String readMultilineResponse(BufferedReader text) throws IOException {
        StringBuilder lines = new StringBuilder();
        while (true) {
            String line = text.readLine();
            if (line == null) 
                throw new IOException("S: Server unawares closed the connection");
            if (line.equals(".")) 
                break;
            if (line.startsWith("."))
                line = line.substring(1);
            lines.append("\n").append(line);
        }
        return lines.toString();
    }
    
    private EmailInfo parseEmail(String emailContent) {
        EmailInfo info = new EmailInfo();
        
        // Extraer From
        Pattern fromPattern = Pattern.compile("From: (.+)", Pattern.CASE_INSENSITIVE);
        Matcher fromMatcher = fromPattern.matcher(emailContent);
        if (fromMatcher.find()) {
            info.from = extractEmailAddress(fromMatcher.group(1));
        }
        
        // Extraer Subject
        Pattern subjectPattern = Pattern.compile("Subject: (.+)", Pattern.CASE_INSENSITIVE);
        Matcher subjectMatcher = subjectPattern.matcher(emailContent);
        if (subjectMatcher.find()) {
            info.subject = subjectMatcher.group(1).trim();
        }
        
        return info;
    }
    
    private String extractEmailAddress(String fromField) {
        // Extraer email de campos como "Name <email@domain.com>" o "email@domain.com"
        Pattern emailPattern = Pattern.compile("<(.+?)>|([\\w.-]+@[\\w.-]+\\.[a-zA-Z]+)");
        Matcher matcher = emailPattern.matcher(fromField);
        if (matcher.find()) {
            return matcher.group(1) != null ? matcher.group(1) : matcher.group(2);
        }
        return fromField.trim();
    }
    
    private int extractMessageCount(String statResponse) {
        Pattern pattern = Pattern.compile("\\+OK (\\d+)");
        Matcher matcher = pattern.matcher(statResponse);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return 0;
    }
    
    private static class EmailInfo {
        String from;
        String subject;
    }
}
