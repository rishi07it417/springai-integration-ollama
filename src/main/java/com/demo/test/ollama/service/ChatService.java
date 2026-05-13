package com.demo.test.ollama.service;

import com.demo.test.ollama.model.AppChatResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;

@Service
public class ChatService {

    private final ChatClient customChatClient;

    ChatService(@Qualifier("customChatClient") ChatClient customChatClient) {
        this.customChatClient = customChatClient;
    }

    public AppChatResponse chat(String message) throws Exception {
       try {
            System.out.println("----------------INDIS-------------");
           AppChatResponse content = this.customChatClient
                   .prompt()
                   .system("  Return valid JSON with:\n" +
                           "            - title\n" +
                           "            - content")
                   .user(message).call().entity(AppChatResponse.class);
           System.out.println("Chat response: " + content.toString());
           return content;
       } catch (ResourceAccessException e) {
           System.out.println("------------------EXCE-------------");
           throw new Exception(e);
       }
    }
}
