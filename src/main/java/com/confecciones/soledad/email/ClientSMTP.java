package com.confecciones.soledad.email;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 * Cliente SMTP para enviar correos electrónicos usando sockets
 */
@Slf4j
@Component
public class ClientSMTP {
    
    @Value("${spring.mail.host:mail.tecnoweb.org.bo}")
    private String server;
    
    @Value("${spring.mail.port:25}")
    private int port;
    
    @Value("${spring.mail.username:grupo07sa@tecnoweb.org.bo}")
    private String emisor;
    
    public boolean sendEmail(String toEmail, String subject, String body) {
        return sendReply(toEmail, subject, body);
    }
    
    public boolean sendReply(String userReceiving, String originalSubject, String message) {
        try (Socket socket = new Socket(server, port);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             DataOutputStream salida = new DataOutputStream(socket.getOutputStream())) {

            log.info("Conectado al servidor SMTP");
            log.debug("S: {}", entrada.readLine());

            sendCommand(salida, entrada, "HELO " + server + "\r\n");
            sendCommand(salida, entrada, "MAIL FROM: <" + emisor + ">\r\n");
            sendCommand(salida, entrada, "RCPT TO: <" + userReceiving + ">\r\n");
            sendCommand(salida, entrada, "DATA\r\n");
            
            // Limpiar el mensaje: eliminar todos los \r primero para evitar duplicados
            String cleanMessage = message.replace("\r", "");
            
            // Construir email con saltos de línea correctos (\r\n) como en tecno_proyect
            String emailContent = "From: " + emisor + "\r\n" +
                                 "To: " + userReceiving + "\r\n" +
                                 "Subject: Re: " + originalSubject + "\r\n" +
                                 "\r\n" +
                                 cleanMessage.replace("\n", "\r\n") + "\r\n.\r\n";
            
            salida.writeBytes(emailContent);
            String dataResponse = readResponse(entrada);
            log.debug("S: {}", dataResponse.trim());
            
            sendCommand(salida, entrada, "QUIT\r\n");
            
            log.info("Correo enviado exitosamente a: {}", userReceiving);
            return true;

        } catch (Exception e) {
            log.error("Error al enviar correo a {}: {}", userReceiving, e.getMessage(), e);
            return false;
        }
    }
    
    private void sendCommand(DataOutputStream output, BufferedReader input, String command) throws IOException {
        output.writeBytes(command);
        String response = readResponse(input);
        int codeResponse = Integer.parseInt(response.substring(0, 3));
        if (codeResponse >= 400) {
            throw new IOException("No se pudo enviar el correo, error durante el comando: " + command + ".\nError: " + response);
        }
        log.debug("S: {}", response.trim());
    }

    private static String readResponse(BufferedReader text) throws IOException {
        StringBuilder lines = new StringBuilder();
        String line;
        while ((line = text.readLine()) != null) {
            lines.append(line).append("\n");
            if (line.length() > 3 && line.charAt(3) == ' ') break;
        }
        if (line == null) {
            throw new IOException("S: Server unawares closed the connection.");
        }
        return lines.toString();
    }
}
