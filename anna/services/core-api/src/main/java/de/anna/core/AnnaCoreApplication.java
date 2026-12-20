package de.anna.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class AnnaCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(AnnaCoreApplication.class, args);
    }
}
