package de.anna.core.dialog;

import de.anna.core.voice.ChatMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;

/**
 * Minimaler, flüchtiger Kurzzeitkontext für Anschlussfragen (Phase 0).
 * Nur im Arbeitsspeicher, begrenzt in Länge und Anzahl – keine Persistenz von Gesprächen.
 * Später: tenant-gebunden und mit Einwilligung (ConversationMemory-Datenobjekt).
 */
@Component
class ConversationMemory {

    private final int maxMessages;
    private final Map<String, List<ChatMessage>> conversations;

    ConversationMemory(DialogProperties props) {
        this.maxMessages = props.maxContextMessages();
        int maxConversations = props.maxConversations();
        this.conversations = new LinkedHashMap<>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, List<ChatMessage>> eldest) {
                return size() > maxConversations;
            }
        };
    }

    synchronized List<ChatMessage> history(String conversationId) {
        return List.copyOf(conversations.getOrDefault(conversationId, List.of()));
    }

    synchronized void append(String conversationId, ChatMessage user, ChatMessage assistant) {
        List<ChatMessage> list = new ArrayList<>(conversations.getOrDefault(conversationId, List.of()));
        list.add(user);
        list.add(assistant);
        while (list.size() > maxMessages) {
            list.removeFirst();
        }
        conversations.put(conversationId, list);
    }
}
