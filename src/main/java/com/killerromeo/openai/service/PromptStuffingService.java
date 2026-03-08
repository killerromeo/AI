package com.killerromeo.openai.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PromptStuffingService {

    private final ChatClient chatClient;
    private final Resource promptStuffingResource;

    public String processMessage(String message) {
        return chatClient.prompt()
                .options(OpenAiChatOptions.builder()
                        .model(OpenAiApi.ChatModel.GPT_3_5_TURBO)
                        .temperature(0.6)
                        .maxTokens(300)
                        .build())
                .system(promptStuffingResource)
                .user(message)
                .call()
                .content();
    }
}