package com.jarvis.jarvisai.chat.controller;

import org.springframework.web.bind.annotation.*;

import com.jarvis.jarvisai.chat.dto.ChatRequest;
import com.jarvis.jarvisai.chat.dto.ChatResponse;
import com.jarvis.jarvisai.chat.service.ChatService;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {

        String reply = chatService.getReply(request.getMessage());

        return new ChatResponse(reply);
    }
}