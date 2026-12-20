package de.anna.core.voice.scaleway;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import de.anna.core.voice.ChatMessage;
import de.anna.core.voice.LanguageModel;
import de.anna.core.voice.VoiceAdapterException;
import java.util.List;
import java.util.Locale;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

/**
 * LLM-Adapter für die OpenAI-kompatible Chat-Completions-Schnittstelle der Scaleway Generative APIs.
 * Endpunkt und Modell sind konfigurierbar und vor produktiver Nutzung zu verifizieren.
 */
@Component
@Profile("scaleway")
public class ScalewayLanguageModel implements LanguageModel {

    private final RestClient client;
    private final String model;

    public ScalewayLanguageModel(ScalewayProperties props, RestClient.Builder builder) {
        var requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(props.timeout());
        requestFactory.setReadTimeout(props.timeout());
        this.client = builder
                .baseUrl(props.baseUrl())
                .requestFactory(requestFactory)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + props.apiKey())
                .build();
        this.model = props.model();
    }

    @Override
    public String complete(List<ChatMessage> messages) {
        var request = new CompletionRequest(model, messages.stream()
                .map(m -> new Message(m.role().name().toLowerCase(Locale.ROOT), m.content()))
                .toList(), 0.3, 300);
        try {
            CompletionResponse response = client.post()
                    .uri("/chat/completions")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .body(CompletionResponse.class);
            if (response == null || response.choices() == null || response.choices().isEmpty()) {
                throw new VoiceAdapterException("Leere LLM-Antwort", null);
            }
            return response.choices().getFirst().message().content();
        } catch (RestClientException e) {
            // Keine Request-/Response-Inhalte in die Fehlermeldung übernehmen.
            throw new VoiceAdapterException("LLM-Aufruf fehlgeschlagen: " + e.getClass().getSimpleName(), e);
        }
    }

    record Message(String role, String content) { }

    record CompletionRequest(String model, List<Message> messages, double temperature, int max_tokens) { }

    @JsonIgnoreProperties(ignoreUnknown = true)
    record CompletionResponse(List<Choice> choices) { }

    @JsonIgnoreProperties(ignoreUnknown = true)
    record Choice(Message message) { }
}
