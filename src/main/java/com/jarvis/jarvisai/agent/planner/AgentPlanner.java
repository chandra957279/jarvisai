package com.jarvis.jarvisai.agent.planner;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jarvis.jarvisai.ai.service.GeminiService;

@Service
public class AgentPlanner {

    private final GeminiService geminiService;

    public AgentPlanner(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    public List<String> decideTool(String question) {

        String prompt = """
You are an AI agent.

Available tools:

SEARCH
PDF
CHAT

Choose ONLY one tool.

Rules:

SEARCH
- latest news
- current events
- weather
- sports
- stock market

PDF
- uploaded document
- resume
- pdf

CHAT
- everything else

Question:
%s

Return ONLY ONE WORD.

Example:

SEARCH

or

PDF

or

CHAT
""".formatted(question);

        return List.of(
                geminiService.askGemini(prompt)
                        .trim()
                        .toUpperCase()
        );
    }

}