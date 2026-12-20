package de.anna.core.dialog;

/** Siehe packages/api-contracts/openapi.yaml#/components/schemas/DialogTurnResponse. */
public record DialogTurnResponse(
        String conversationId,
        String replyText,
        String audioUrl,
        Object proposedAction) {
}
