package com.jarvis.jarvisai.controller;

import org.springframework.web.bind.annotation.*;

import com.jarvis.jarvisai.pdf.rag.PdfEmbeddingService;

@RestController
@RequestMapping("/embedding")
public class EmbeddingController {

    private final PdfEmbeddingService pdfEmbeddingService;

    public EmbeddingController(
            PdfEmbeddingService pdfEmbeddingService) {

        this.pdfEmbeddingService = pdfEmbeddingService;
    }

    @PostMapping("/generate")
    public String generateEmbeddings() {

        pdfEmbeddingService.generateEmbeddings();

        return "Embeddings generated successfully.";
    }
}