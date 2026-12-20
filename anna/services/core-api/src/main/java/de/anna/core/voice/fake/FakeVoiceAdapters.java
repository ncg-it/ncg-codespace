package de.anna.core.voice.fake;

import de.anna.core.voice.ChatMessage;
import de.anna.core.voice.LanguageModel;
import de.anna.core.voice.SpeechToText;
import de.anna.core.voice.TextToSpeech;
import java.util.List;
import java.util.Optional;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/** Deterministische Adapter ohne Netzaufrufe – Default für lokale Entwicklung und CI. */
@Configuration
@Profile("!scaleway")
public class FakeVoiceAdapters {

    @Bean
    LanguageModel fakeLanguageModel() {
        return messages -> {
            String lastUser = lastUserMessage(messages);
            return "Ich habe verstanden: „" + lastUser + "“. (Testantwort ohne KI-Dienst)";
        };
    }

    @Bean
    SpeechToText fakeSpeechToText() {
        return (audio, mimeType, locale) -> "Hallo Anna";
    }

    @Bean
    TextToSpeech fakeTextToSpeech() {
        return (text, locale) -> Optional.empty();
    }

    private static String lastUserMessage(List<ChatMessage> messages) {
        for (int i = messages.size() - 1; i >= 0; i--) {
            if (messages.get(i).role() == ChatMessage.Role.USER) {
                return messages.get(i).content();
            }
        }
        return "";
    }
}
