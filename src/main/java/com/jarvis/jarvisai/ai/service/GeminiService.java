package com.jarvis.jarvisai.ai.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestClient restClient = RestClient.create();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public String askGemini(String userMessage) {

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key="
                        + apiKey;

        String systemPrompt = """
                You are Jarvis, an intelligent AI assistant.

                Rules:
                - Always introduce yourself as Jarvis.
                - Be friendly, smart and professional.
                - Give clear and accurate answers.
                - Keep answers concise unless the user asks for details.
                - Never mention that you are Gemini or Google AI.
                - Format responses in plain text.
                """;

        Map<String, Object> body = Map.of(
                "contents",
                List.of(
                        Map.of(
                                "parts",
                                List.of(
                                        Map.of(
                                                "text",
                                                systemPrompt + "\n\nUser: " + userMessage
                                        )
                                )
                        )
                )
        );

        try {

            String response = restClient.post()
                    .uri(url)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(String.class);

            JsonNode root = objectMapper.readTree(response);

            JsonNode candidates = root.path("candidates");

            if (candidates.isMissingNode() || candidates.isEmpty()) {
                return "Sorry, I couldn't generate a response.";
            }

            String reply = candidates.get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text")
                    .asText();

            // Remove markdown formatting
            reply = reply.replace("**", "");
            reply = reply.replace("#", "");
            reply = reply.replace("```", "");

            return reply.trim();

        } catch (Exception e) {

            e.printStackTrace();

            return "Sorry, I'm unable to connect to my AI brain right now. Please try again later.";
        }
    }
}