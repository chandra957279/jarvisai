package com.jarvis.jarvisai.memory.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "memory")
public class Memory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userEmail;

    @Column(length = 1000)
    private String memoryKey;

    @Column(columnDefinition = "TEXT")
    private String memoryValue;

    private LocalDateTime createdAt;

    public Memory() {
    }

    public Memory(String userEmail, String memoryKey, String memoryValue) {
        this.userEmail = userEmail;
        this.memoryKey = memoryKey;
        this.memoryValue = memoryValue;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getMemoryKey() {
        return memoryKey;
    }

    public void setMemoryKey(String memoryKey) {
        this.memoryKey = memoryKey;
    }

    public String getMemoryValue() {
        return memoryValue;
    }

    public void setMemoryValue(String memoryValue) {
        this.memoryValue = memoryValue;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}