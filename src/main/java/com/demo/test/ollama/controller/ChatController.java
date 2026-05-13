package com.demo.test.ollama.controller;

import com.demo.test.ollama.model.AppChatResponse;
import com.demo.test.ollama.service.ChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/chat")
    public AppChatResponse chat(@RequestParam(name = "message", required = true) String message) {
       try {
           return this.chatService.chat(message);
       } catch (Exception e) {
           System.out.println("exception : " + e.toString());
           return AppChatResponse.builder().title("error").content(e.getMessage()).build();
       }

    }
}
