package com.faciladmin.ai.infrastructure.voice;

import org.springframework.stereotype.Component;

@Component
public class VoiceTranscriptionServiceAdapter implements VoiceTranscriptionService {

    @Override
    public String transcribe(byte[] audio, String languageCode) {
        throw new UnsupportedOperationException("To be implemented");
    }
}
