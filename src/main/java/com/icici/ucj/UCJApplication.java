package com.icici.ucj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * UCJ - Unified Customer Journey
 * Credit Card Sourcing Platform - ICICI Bank
 * Author: Nayana Vaity (Chief Manager IT)
 */
@SpringBootApplication
@EnableAsync
@EnableScheduling
public class UCJApplication {
    public static void main(String[] args) {
        SpringApplication.run(UCJApplication.class, args);
    }
}
