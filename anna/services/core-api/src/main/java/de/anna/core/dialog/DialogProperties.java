package de.anna.core.dialog;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("anna.dialog")
public record DialogProperties(int maxContextMessages, int maxConversations) {
}
