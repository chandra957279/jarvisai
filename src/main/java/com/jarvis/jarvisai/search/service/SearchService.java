package com.jarvis.jarvisai.search.service;

import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jarvis.jarvisai.search.client.TavilyConfig;

@Service
public class SearchService {

    private final TavilyConfig config;
    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    public SearchService(TavilyConfig config) {

        this.config = config;

        this.restClient = RestClient.builder()
                .baseUrl("https://api.tavily.com")
                .build();

        this.objectMapper = new ObjectMapper();
    }

    public String search(String query) {

        try {

            Map<String, Object> request = Map.of(
                    "api_key", config.getApiKey(),
                    "query", query,
                    "search_depth", "advanced",
                    "include_answer", false
            );

            String response = restClient.post()
                    .uri("/search")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .body(String.class);

            JsonNode root = objectMapper.readTree(response);

            StringBuilder context = new StringBuilder();

            JsonNode results = root.path("results");

            if (!results.isArray() || results.isEmpty()) {
                return "No search results found.";
            }

            for (JsonNode result : results) {

                context.append("Title: ")
                        .append(result.path("title").asText())
                        .append("\n");

                context.append("Content: ")
                        .append(result.path("content").asText())
                        .append("\n");

                context.append("URL: ")
                        .append(result.path("url").asText())
                        .append("\n\n");
            }

            return context.toString();

        } catch (Exception e) {

            e.printStackTrace();

            return "Search failed: " + e.getMessage();
        }
    }

    public String searchContext(String query) {
        return search(query);
    }
}