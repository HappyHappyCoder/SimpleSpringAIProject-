package com.marve.simplespringaiproject.service;

public class OpenAiApiKeyMissingException extends RuntimeException {
    public OpenAiApiKeyMissingException(String message) {
        super(message);
    }
}
