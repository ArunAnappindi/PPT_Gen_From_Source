package com.pptgen;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Main Spring Boot application entry point for PPT Generator from Web Sources
 */
@SpringBootApplication
@EnableAsync
public class PptGeneratorApplication {

  public static void main(String[] args) {
    SpringApplication.run(PptGeneratorApplication.class, args);
  }
}

