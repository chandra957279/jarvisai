package com.jarvis.jarvisai.agent;

import org.springframework.stereotype.Component;

@Component
public class ToolRouter {

    public ToolType decide(String message) {

        String text = message.toLowerCase();

        // PDF
        if (text.contains("pdf")
                || text.contains("resume")
                || text.contains("document")) {

            return ToolType.PDF;
        }

        // Memory
        if (text.contains("my name")
                || text.contains("remember")
                || text.contains("who am i")) {

            return ToolType.MEMORY;
        }

        // Internet
        if (text.contains("latest")
                || text.contains("today")
                || text.contains("news")
                || text.contains("current")
                || text.contains("yesterday")) {

            return ToolType.SEARCH;
        }

        return ToolType.CHAT;
    }

}