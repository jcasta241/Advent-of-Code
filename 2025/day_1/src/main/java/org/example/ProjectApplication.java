package org.example;

import org.example.orchestrator.RotationOrchestrator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class ProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjectApplication.class, args);
    }

    // Runs after Spring Boot starts and injects the orchestrator automatically
    @Bean
    @ConditionalOnProperty(name = "run.orchestrator", havingValue = "true", matchIfMissing = true)
    public CommandLineRunner run(RotationOrchestrator orchestrator) {
        return args -> orchestrator.run();
    }
}
