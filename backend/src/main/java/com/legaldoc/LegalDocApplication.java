package com.legaldoc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class LegalDocApplication {
    public static void main(String[] args) {
        SpringApplication.run(LegalDocApplication.class, args);
    }
}