package com.jarvis.jarvisai.pdf.rag;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.jarvis.jarvisai.ai.service.EmbeddingService;

@Service
public class VectorSearchService {

    private final EmbeddingService embeddingService;
    private final JdbcTemplate vectorJdbcTemplate;

    public VectorSearchService(
            EmbeddingService embeddingService,
            @Qualifier("vectorJdbcTemplate")
            JdbcTemplate vectorJdbcTemplate) {

        this.embeddingService = embeddingService;
        this.vectorJdbcTemplate = vectorJdbcTemplate;
    }

    public List<Map<String, Object>> search(
            String question,
            int limit) {

        // 1. Generate embedding for the user's question
        List<Double> embedding =
                embeddingService.generateEmbedding(question);

        // 2. Convert embedding to PostgreSQL vector format
        String vector =
                embedding.toString();

        // 3. Search using cosine distance
        String sql = """
                SELECT
                    id,
                    chunk_index,
                    content,
                    embedding <=> ?::vector AS distance
                FROM pdf_embeddings
                ORDER BY embedding <=> ?::vector
                LIMIT ?
                """;

        // 4. Execute vector similarity search
        return vectorJdbcTemplate.queryForList(
                sql,
                vector,
                vector,
                limit
        );
    }
}