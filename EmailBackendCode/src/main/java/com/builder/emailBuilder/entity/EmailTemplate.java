package com.builder.emailBuilder.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "email_templates")
public class EmailTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String templateName;
    private String Subject;
    private String assignTo;

    @Lob
    private String html;

    @Lob
    @Column(columnDefinition = "JSON")
    private String design;

    @CreationTimestamp
    private LocalDateTime createdAt;

    // Getters & setters
}