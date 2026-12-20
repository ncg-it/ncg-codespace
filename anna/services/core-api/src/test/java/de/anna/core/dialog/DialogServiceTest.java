package de.anna.core.dialog;

import static org.assertj.core.api.Assertions.assertThat;

import de.anna.core.voice.ChatMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class DialogServiceTest {

    private final List<List<ChatMessage>> calls = new ArrayList<>();
    private final DialogService service = new DialogService(
            messages -> {
                calls.add(List.copyOf(messages));
                return "Antwort " + calls.size();
            },
            (text, locale) -> Optional.empty(),
            new ConversationMemory(new DialogProperties(4, 10)));

    @Test
    void keepsShortContextForFollowUpQuestions() {
        var first = service.handle(new DialogTurnRequest("dev", null, "Was steht heute an?", null));
        service.handle(new DialogTurnRequest("dev", first.conversationId(), "Und morgen?", null));

        List<ChatMessage> second = calls.get(1);
        assertThat(second).extracting(ChatMessage::role).containsExactly(
                ChatMessage.Role.SYSTEM, ChatMessage.Role.USER, ChatMessage.Role.ASSISTANT, ChatMessage.Role.USER);
        assertThat(second.get(2).content()).isEqualTo("Antwort 1");
    }

    @Test
    void boundsContextLength() {
        String id = service.handle(new DialogTurnRequest("dev", null, "1", null)).conversationId();
        for (int i = 2; i <= 5; i++) {
            service.handle(new DialogTurnRequest("dev", id, String.valueOf(i), null));
        }
        // System-Prompt + max. 4 Kontextnachrichten + aktuelle Frage
        assertThat(calls.getLast()).hasSize(6);
    }

    @Test
    void newConversationsDoNotShareContext() {
        service.handle(new DialogTurnRequest("dev", null, "Geheimnis", null));
        service.handle(new DialogTurnRequest("dev", null, "Hallo", null));
        assertThat(calls.getLast()).hasSize(2);
    }

    @Test
    void chatMessageToStringRedactsContent() {
        assertThat(ChatMessage.user("privat").toString()).doesNotContain("privat");
    }
}
