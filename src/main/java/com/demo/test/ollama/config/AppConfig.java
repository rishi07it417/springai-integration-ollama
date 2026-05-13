package com.demo.test.ollama.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static com.demo.test.ollama.contants.AppContants.*;

@Configuration
public class AppConfig {

    private final ChatClient.Builder chatClientBuilder;

    public AppConfig(ChatClient.Builder chatClientBuilder) {
        this.chatClientBuilder = chatClientBuilder;
    }


    @Bean
    public ChatClient customChatClient() {

        return this.chatClientBuilder
                .defaultOptions(ChatOptions.builder()
                        .model(OLLAMA_MODEL)
                )
                .build();
    }
}