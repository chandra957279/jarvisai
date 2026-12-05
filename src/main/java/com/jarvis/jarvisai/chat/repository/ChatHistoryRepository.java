package com.jarvis.jarvisai.chat.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jarvis.jarvisai.chat.entity.ChatHistory;

public interface ChatHistoryRepository
        extends JpaRepository<ChatHistory, Long> {

    List<ChatHistory> findByUserEmailOrderByCreatedAtDesc(String userEmail);

}