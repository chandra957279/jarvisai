package com.jarvis.jarvisai.pdf.rag;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.jarvis.jarvisai.ai.service.EmbeddingService;
import com.jarvis.jarvisai.pdf.entity.PdfChunk;
import com.jarvis.jarvisai.pdf.repository.PdfChunkRepository;

@Service
public class PdfEmbeddingService {

    private final EmbeddingService embeddingService;
    private final PdfChunkRepository pdfChunkRepository;
    private final JdbcTemplate vectorJdbcTemplate;

    public PdfEmbeddingService(
            EmbeddingService embeddingService,
            PdfChunkRepository pdfChunkRepository,
            @Qualifier("vectorJdbcTemplate")
            JdbcTemplate vectorJdbcTemplate) {

        this.embeddingService = embeddingService;
        this.pdfChunkRepository = pdfChunkRepository;
        this.vectorJdbcTemplate = vectorJdbcTemplate;
    }

    public void generateEmbeddings() {

        List<PdfChunk> chunks =
                pdfChunkRepository.findAll();

        System.out.println("=================================");
        System.out.println("TOTAL CHUNKS: " + chunks.size());
        System.out.println("=================================");

        if (chunks.isEmpty()) {
            System.out.println("No PDF chunks found.");
            return;
        }

        // Remove old embeddings before generating new ones
        vectorJdbcTemplate.update(
                "DELETE FROM pdf_embeddings"
        );

        for (PdfChunk chunk : chunks) {

            System.out.println(
                    "Generating embedding for chunk: "
                    + chunk.getChunkIndex()
            );

            List<Double> embedding =
                    embeddingService.generateEmbedding(
                            chunk.getContent()
                    );

            String vector =
                    embedding.toString();

            vectorJdbcTemplate.update(
                    """
                    INSERT INTO pdf_embeddings
                    (chunk_index, content, embedding)
                    VALUES (?, ?, ?::vector)
                    """,
                    chunk.getChunkIndex(),
                    chunk.getContent(),
                    vector
            );

            System.out.println(
                    "Stored chunk "
                    + chunk.getChunkIndex()
                    + " | dimensions: "
                    + embedding.size()
            );
        }

        System.out.println("=================================");
        System.out.println("ALL EMBEDDINGS STORED SUCCESSFULLY");
        System.out.println("=================================");
    }
}