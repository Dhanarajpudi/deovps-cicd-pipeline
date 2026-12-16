
package com.devops.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to my Automated DevOps CI/CD Pipeline!";
    }

    @GetMapping("/health")
    public String health() {
        return "Application Status: UP";
    }

    @GetMapping("/info")
    public String info() {
        return "Deployed using Jenkins, Maven, Docker and AWS EC2";
    }
}

