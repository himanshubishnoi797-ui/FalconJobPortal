package com.falcon.jobportal.service;

import com.falcon.jobportal.dto.ContactForm;
import com.falcon.jobportal.entity.ContactMessage;
import com.falcon.jobportal.repository.ContactMessageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Service
public class ContactService {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final ContactMessageRepository contactMessageRepository;
    private final EmailService emailService;

    public ContactService(ContactMessageRepository contactMessageRepository, EmailService emailService) {
        this.contactMessageRepository = contactMessageRepository;
        this.emailService = emailService;
    }

    @Transactional
    public ContactMessage submitContact(ContactForm form) {
        ContactMessage msg = new ContactMessage();
        msg.setName(form.getName().trim());
        msg.setEmail(form.getEmail().trim());
        msg.setSubject(form.getSubject().trim());
        msg.setMessage(form.getMessage().trim());
        msg.setDate1(LocalDate.now().format(DATE_FMT));
        msg.setTime1(LocalTime.now().format(TIME_FMT));

        ContactMessage saved = contactMessageRepository.save(msg);

        String subject = "Thank you " + saved.getName();
        String body = "Thank you for contacting Falcon. Our team will contact you as soon as possible regarding your inquiry on '"
                + saved.getSubject() + "'.\n\n" + saved.getMessage();
        emailService.sendAcknowledgement(saved.getEmail(), subject, body);

        return saved;
    }
}
