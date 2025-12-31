package com.builder.emailBuilder.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Table(name = "email_queue")
public class EmailQueue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String toEmail;
    private String subject;

    @ManyToOne
    @JoinColumn(name = "template_id")
    private EmailTemplate template;

    private String status;   // PENDING, SENT, FAILED
    private int retryCount;

    private LocalDateTime createdAt;
    private LocalDateTime sentAt;
    private String errorMessage;

    // getters & setters
}

