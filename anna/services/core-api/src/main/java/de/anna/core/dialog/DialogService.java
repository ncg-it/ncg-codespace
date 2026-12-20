package de.anna.core.dialog;

import de.anna.core.voice.ChatMessage;
import de.anna.core.voice.LanguageModel;
import de.anna.core.voice.TextToSpeech;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

/** Orchestriert einen Dialogschritt: Kontext → LLM → TTS (Konzept §5.2). */
@Service
public class DialogService {

    static final String SYSTEM_PROMPT = """
            Du bist Anna, eine freundliche, geduldige Alltagsassistentin für ältere Menschen.
            Antworte auf Deutsch in kurzen, klaren Sätzen (höchstens drei), ohne Fachbegriffe.
            Du stellst keine Diagnosen, gibst keine medizinischen Ratschläge und versprichst keine Hilfe in Notfällen.
            Bei einem Notfall sage deutlich, dass die Person sofort die 112 oder ihren Hausnotruf rufen soll.
            Wenn du etwas nicht weißt, sag es ehrlich.
            """;

    private final LanguageModel languageModel;
    private final TextToSpeech textToSpeech;
    private final ConversationMemory memory;

    public DialogService(LanguageModel languageModel, TextToSpeech textToSpeech, ConversationMemory memory) {
        this.languageModel = languageModel;
        this.textToSpeech = textToSpeech;
        this.memory = memory;
    }

    public DialogTurnResponse handle(DialogTurnRequest request) {
        String conversationId = request.conversationId() == null || request.conversationId().isBlank()
                ? UUID.randomUUID().toString()
                : request.conversationId();

        List<ChatMessage> messages = new ArrayList<>();
        messages.add(ChatMessage.system(SYSTEM_PROMPT));
        messages.addAll(memory.history(conversationId));
        ChatMessage userMessage = ChatMessage.user(request.text().strip());
        messages.add(userMessage);

        String reply = languageModel.complete(messages).strip();
        memory.append(conversationId, userMessage, ChatMessage.assistant(reply));

        String audioUrl = textToSpeech.synthesize(reply, request.localeOrDefault()).orElse(null);
        return new DialogTurnResponse(conversationId, reply, audioUrl, null);
    }
}
