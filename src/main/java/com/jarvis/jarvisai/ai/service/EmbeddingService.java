package com.jarvis.jarvisai.ai.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class EmbeddingService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestClient restClient = RestClient.create();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<Double> generateEmbedding(String text) {

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-embedding-001:embedContent?key="
                        + apiKey;

        Map<String, Object> body = Map.of(
                "model", "models/gemini-embedding-001",
                "content", Map.of(
                        "parts", List.of(
                                Map.of("text", text)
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

            JsonNode values = root
                    .path("embedding")
                    .path("values");

            if (!values.isArray()) {
                throw new RuntimeException(
                        "Embedding API returned an invalid response: "
                                + response);
            }

            List<Double> embedding = new ArrayList<>();

            for (JsonNode value : values) {
                embedding.add(value.asDouble());
            }

            return embedding;

        } catch (Exception e) {

            e.printStackTrace();

            throw new RuntimeException(
                    "Failed to generate embedding: "
                            + e.getMessage(), e);
        }
    }
}