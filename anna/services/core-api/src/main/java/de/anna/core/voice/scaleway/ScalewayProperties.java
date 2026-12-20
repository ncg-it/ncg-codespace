package de.anna.core.voice.scaleway;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("anna.scaleway")
public record ScalewayProperties(String baseUrl, String apiKey, String model, Duration timeout) {
}
