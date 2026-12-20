package de.anna.core.voice;

/** Port zur Spracherkennung (ADR 0004). Roh-Audio wird nicht persistiert. */
public interface SpeechToText {

    String transcribe(byte[] audio, String mimeType, String locale);
}
