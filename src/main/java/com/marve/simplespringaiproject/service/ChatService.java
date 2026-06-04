package com.marve.simplespringaiproject.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class ChatService {

    private static final String PLACEHOLDER_API_KEY = "local-placeholder";

    private final ChatClient chatClient;
    private final String apiKey;
    private final String systemPrompt;
    private final String modelName;

    public ChatService(ChatClient.Builder builder,
                       @Value("${spring.ai.openai.api-key:local-placeholder}") String apiKey,
                       @Value("${app.chat.system-prompt}") String systemPrompt,
                       @Value("${spring.ai.openai.chat.options.model:gpt-4o-mini}") String modelName) {
        this.chatClient = builder.build();
        this.apiKey = apiKey;
        this.systemPrompt = systemPrompt;
        this.modelName = modelName;
    }

    public String replyTo(String message) {
        if (!StringUtils.hasText(apiKey) || PLACEHOLDER_API_KEY.equals(apiKey)) {
            throw new OpenAiApiKeyMissingException(
                    "请先配置 OPENAI_API_KEY 或 spring.ai.openai.api-key，然后再调用 /api/chat"
            );
        }

        return chatClient.prompt()
                .system(systemPrompt)
                .user(message)
                .call()
                .content();
    }

    public String modelName() {
        return modelName;
    }
}
