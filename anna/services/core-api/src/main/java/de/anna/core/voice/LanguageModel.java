package de.anna.core.voice;

import java.util.List;

/** Port zum LLM (ADR 0004). Implementierungen dürfen keine Inhalte loggen. */
public interface LanguageModel {

    String complete(List<ChatMessage> messages);
}
