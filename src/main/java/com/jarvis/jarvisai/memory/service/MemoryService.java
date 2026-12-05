package com.jarvis.jarvisai.memory.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.jarvis.jarvisai.memory.entity.Memory;
import com.jarvis.jarvisai.memory.repository.MemoryRepository;

@Service
public class MemoryService {

    private final MemoryRepository memoryRepository;

    public MemoryService(MemoryRepository memoryRepository) {
        this.memoryRepository = memoryRepository;
    }

    // Save or update a memory
    public void saveMemory(String userEmail, String key, String value) {

        Optional<Memory> existing =
                memoryRepository.findByUserEmailAndMemoryKey(userEmail, key);

        if (existing.isPresent()) {
            Memory memory = existing.get();
            memory.setMemoryValue(value);
            memoryRepository.save(memory);
        } else {
            memoryRepository.save(new Memory(userEmail, key, value));
        }
    }

    // Get a specific memory
    public String getMemory(String userEmail, String key) {

        return memoryRepository
                .findByUserEmailAndMemoryKey(userEmail, key)
                .map(Memory::getMemoryValue)
                .orElse(null);
    }

    // Get all memories
    public List<Memory> getAllMemories(String userEmail) {
        return memoryRepository.findByUserEmail(userEmail);
    }
}