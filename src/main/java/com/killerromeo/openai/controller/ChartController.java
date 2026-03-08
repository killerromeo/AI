package com.killerromeo.openai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/v1")
public class ChartController {

    private final ChatClient chatClient;

    @Value("classpath:/templates/promptEmailTemplate.st")
    private Resource emailTemplateResource;

    public ChartController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    private String loadPromptTemplate(String customerName, String customerMessage) {
        try {
            String template = new String(emailTemplateResource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            return template
                    .replace("{customerName}", customerName)
                    .replace("{customerMessage}", customerMessage);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load prompt template", e);
        }
    }

    @GetMapping("/email")
    public String draftEmail(@RequestParam("customerName") String customerName,
                             @RequestParam("customerMessage") String customerMessage) {

        String prompt = loadPromptTemplate(customerName, customerMessage);

        System.out.println("prompt: " + prompt);

        return chatClient
                .prompt()
                .system(prompt)
                .call()
                .content();
    }
}