package com.builder.emailBuilder.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class EmailTemplateDTO {
    private String name;
    private String html;
    private String design;
    private String templateName;
    private String Subject;
    private String assignTo;

}

