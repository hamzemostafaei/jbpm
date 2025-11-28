package dev.hamze.jbpm.launcher;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "dev.hamze.jbpm")
public class JBPMApplication {
    static void main() {
        SpringApplication.run(JBPMApplication.class);
    }
}
