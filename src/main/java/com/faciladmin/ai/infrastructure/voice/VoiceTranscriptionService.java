package com.faciladmin.ai.infrastructure.voice;

/**
 * Port/adapter for transcribing voice input into text before it reaches the AI Orchestrator.
 */
public interface VoiceTranscriptionService {

    String transcribe(byte[] audio, String languageCode);
}
