package com.jarvis.jarvisai.chat.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.jarvis.jarvisai.agent.AgentService;
import com.jarvis.jarvisai.ai.service.GeminiService;
import com.jarvis.jarvisai.chat.entity.ChatHistory;
import com.jarvis.jarvisai.chat.memory.ChatMemoryService;
import com.jarvis.jarvisai.chat.repository.ChatHistoryRepository;
import com.jarvis.jarvisai.memory.service.MemoryService;

@Service
public class ChatService {

    
    private final ChatMemoryService chatMemoryService;
    private final ChatHistoryRepository chatHistoryRepository;
    private final MemoryService memoryService;
    private final AgentService agentService;

    public ChatService(
            GeminiService geminiService,
            ChatMemoryService chatMemoryService,
            ChatHistoryRepository chatHistoryRepository,
            MemoryService memoryService,
            AgentService agentService) {

       
        this.chatMemoryService = chatMemoryService;
        this.chatHistoryRepository = chatHistoryRepository;
        this.memoryService = memoryService;
        this.agentService = agentService;
    }

    public String getReply(String message) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();
        
        System.out.println("Save chat for "+email);

        String lower = message.toLowerCase().trim();

        // Save user's name
        if (lower.startsWith("my name is ")) {

            String name = message.substring(11).trim();

            System.out.println("Saving Chat For "+name);

            memoryService.saveMemory(email, "name", name);

            return "Nice to meet you, " + name + ". I'll remember your name.";
        }

        // Recall user's name
        if (lower.equals("what is my name?")
                || lower.equals("what's my name?")) {

            String name = memoryService.getMemory(email, "name");

            if (name != null) {
                return "Your name is " + name + ".";
            }

            return "I don't know your name yet. Please tell me by saying 'My name is ...'";
        }

        // Save conversation in RAM
        chatMemoryService.addUserMessage(message);

        // Ask Gemini
        String answer = agentService.process(message);
        // Save AI response in RAM
        chatMemoryService.addJarvisReply(answer);

        // Save chat history in MySQL
        ChatHistory history = new ChatHistory(email, message, answer);
        chatHistoryRepository.save(history);
        System.out.println("Saved chat successfully with id: " + history.getId());

        return answer;
    }

    public void clearMemory() {
        chatMemoryService.clearConversation();
    }
}