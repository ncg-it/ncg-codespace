package de.anna.core.voice;

import java.util.Optional;

/** Port zur Sprachsynthese (ADR 0004). */
public interface TextToSpeech {

    /** @return URL zu kurzlebiger Audiodatei, oder leer, wenn keine Synthese erfolgt ist. */
    Optional<String> synthesize(String text, String locale);
}
