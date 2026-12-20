package de.anna.core.dialog;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Siehe packages/api-contracts/openapi.yaml#/components/schemas/DialogTurnRequest. */
public record DialogTurnRequest(
        @NotBlank @Size(max = 64) String deviceId,
        @Size(max = 64) String conversationId,
        @NotBlank @Size(max = 2000) String text,
        String locale) {

    public String localeOrDefault() {
        return locale == null || locale.isBlank() ? "de-DE" : locale;
    }
}
