package com.builder.emailBuilder.service;

import com.builder.emailBuilder.entity.EmailTemplate;
import com.builder.emailBuilder.repository.EmailTemplateRepository;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class HtmlEmailSender {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private EmailTemplateRepository repository;

    // Runs every 30 seconds
    //@Scheduled(fixedDelay = 30000)
    public void sendScheduledEmail() {

        // 🔹 1. Fetch template from DB (example: id = 1)
        EmailTemplate template =
                repository.findById(14L)
                        .orElseThrow(() -> new RuntimeException("Template not found"));

        String html = template.getHtml();   // 👈 HTML FROM DB
        String to=template.getAssignTo();

        String subject = "Welcome mail";

        try {
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom("noreply@yourapp.com");
            helper.setTo(to);
            helper.setSubject(subject);

            // ✅ HTML email
            helper.setText(html, true);

            mailSender.send(message);

            System.out.println("Email sent successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
