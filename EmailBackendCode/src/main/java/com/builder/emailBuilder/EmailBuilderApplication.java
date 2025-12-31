package com.builder.emailBuilder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class EmailBuilderApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmailBuilderApplication.class, args);
	}

}
