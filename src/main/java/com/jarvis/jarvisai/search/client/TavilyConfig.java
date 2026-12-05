package com.jarvis.jarvisai.search.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TavilyConfig {

    @Value("${tavily.api.key}")
    private String apiKey;

    public String getApiKey() {
        return apiKey;
    }
}