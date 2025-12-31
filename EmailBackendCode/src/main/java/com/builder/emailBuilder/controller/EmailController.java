package com.builder.emailBuilder.controller;

import com.builder.emailBuilder.dto.EmailTemplateDTO;
import com.builder.emailBuilder.entity.EmailQueue;
import com.builder.emailBuilder.entity.EmailTemplate;
import com.builder.emailBuilder.repository.EmailQueueRepository;
import com.builder.emailBuilder.repository.EmailTemplateRepository;

import com.builder.emailBuilder.service.EmailScheduler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/email")
@RestController
public class EmailController {

    @Autowired
    private EmailTemplateRepository repository;

    @Autowired
    private EmailScheduler emailService;

    @PostMapping("/save")
    public ResponseEntity<?> saveMail(@RequestBody EmailTemplateDTO dto){
        EmailTemplate template=new EmailTemplate();
        template.setName(dto.getName());
        template.setHtml(dto.getHtml());
        template.setDesign(dto.getDesign());
        template.setTemplateName(dto.getTemplateName());
        template.setSubject(dto.getSubject());
        template.setAssignTo(dto.getAssignTo());
        repository.save(template);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public EmailTemplate getTemplate(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() ->
                new RuntimeException("Template not found")
        );
    }


        @Autowired
        private EmailQueueRepository emailQueueRepository;


        @Scheduled(fixedDelay = 30000) // every 30 sec
        public void sendScheduledEmails() {

            List<EmailQueue> emails =
                    emailQueueRepository.findTop10ByStatusOrderByCreatedAt("true");

            for (EmailQueue email : emails) {
                try {
                    emailService.sendHtmlTemplate(
                            email.getToEmail(),
                            email.getSubject(),
                            email.getTemplate().getHtml()
                    );

                    email.setStatus("SENT");
                    email.setSentAt(LocalDateTime.now());

                } catch (Exception ex) {
                    email.setStatus("FAILED");
                    email.setErrorMessage(ex.getMessage());
                }

                emailQueueRepository.save(email);
            }
        }


}

