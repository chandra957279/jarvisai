package com.jarvis.jarvisai.chat.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jarvis.jarvisai.chat.entity.ChatHistory;
import com.jarvis.jarvisai.chat.repository.ChatHistoryRepository;

@RestController
public class ChatHistoryController {

    private final ChatHistoryRepository repository;

    public ChatHistoryController(ChatHistoryRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/chat/history")
    public List<ChatHistory> history() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();
        
        System.out.println("Logged in user "+email);

        return repository.findByUserEmailOrderByCreatedAtDesc(email);
    }
}