package com.jarvis.jarvisai.chat.memory;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ChatMemoryService {

    private final List<String> conversation = new ArrayList<>();

    public void addUserMessage(String message) {
        conversation.add("User: " + message);
    }

    public void addJarvisReply(String reply) {
        conversation.add("Jarvis: " + reply);
    }

    public String getConversation() {
        return String.join("\n", conversation);
    }

    public void clearConversation() {
        conversation.clear();
    }
}