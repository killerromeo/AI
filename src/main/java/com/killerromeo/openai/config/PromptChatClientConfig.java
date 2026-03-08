package com.killerromeo.openai.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
public class PromptChatClientConfig {
    @Bean
    public Resource promptStuffingResource(@Value("classpath:/templates/promptStuffingResource.st") Resource resource) {
        return resource;
    }
}