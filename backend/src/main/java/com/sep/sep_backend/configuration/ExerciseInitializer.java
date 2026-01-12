package com.sep.sep_backend.configuration;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

@Configuration
@Order(3)
public class ExerciseInitializer {
    @Bean
    CommandLineRunner exerciseInit() {

        return args -> {
            // Hier kommen unter anderem die Aufgaben rein,
            // dazu gehören zum Beispiel die Single-Choice/Multiple-Choice/Freitext-Aufgaben etc...
        };
    }
}
