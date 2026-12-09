package com.falcon.jobportal.service;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Properties;

@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    private final String host;
    private final int port;
    private final String from;
    private final String username;
    private final String password;

    public EmailService(@Value("${app.mail.host:smtp.gmail.com}") String host,
                        @Value("${app.mail.port:587}") int port,
                        @Value("${app.mail.from:himanshubishnoi432@gmail.com}") String from,
                        @Value("${app.mail.username:}") String username,
                        @Value("${app.mail.password:}") String password) {
        this.host = host;
        this.port = port;
        this.from = from;
        this.username = username;
        this.password = password;
    }

    public boolean sendAcknowledgement(String to, String subject, String text) {
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            log.info("Skipping email to {} because MAIL_USER/MAIL_PASSWORD are not configured.", to);
            return false;
        }

        Properties properties = new Properties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.port", String.valueOf(port));
        properties.put("mail.smtp.host", host);

        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
            message.setFrom(new InternetAddress(from));
            message.setSubject(subject);
            message.setText(text);
            Transport.send(message);
            return true;
        } catch (MessagingException e) {
            log.warn("Failed to send contact acknowledgement email to {}: {}", to, e.getMessage());
            return false;
        }
    }
}
