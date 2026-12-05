package com.jarvis.jarvisai.pdf.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.jarvis.jarvisai.ai.service.GeminiService;
import com.jarvis.jarvisai.pdf.entity.PdfChunk;
import com.jarvis.jarvisai.pdf.repository.PdfChunkRepository;

@Service
public class PdfChatService {

    private final PdfStorageService pdfStorageService;
    private final PdfChunkRepository pdfChunkRepository;
    private final GeminiService geminiService;

    public PdfChatService(
            PdfStorageService pdfStorageService,
            PdfChunkRepository pdfChunkRepository,
            GeminiService geminiService) {

        this.pdfStorageService = pdfStorageService;
        this.pdfChunkRepository = pdfChunkRepository;
        this.geminiService = geminiService;
    }

    public String askQuestion(String question) {

        if (!pdfStorageService.hasPdf()) {
            return "No PDF has been uploaded yet.";
        }

        /*
         * Search the PDF chunks using words from the question.
         */
        List<PdfChunk> relevantChunks =
                findRelevantChunks(question);

        if (relevantChunks.isEmpty()) {

            return "I couldn't find relevant information in the uploaded PDF.";
        }

        /*
         * Build context from relevant chunks.
         */
        StringBuilder context = new StringBuilder();

        for (PdfChunk chunk : relevantChunks) {

            context.append("PDF Chunk ")
                    .append(chunk.getChunkIndex() + 1)
                    .append(":\n");

            context.append(chunk.getContent())
                    .append("\n\n");
        }

        /*
         * Send only relevant information to Gemini.
         */
        String prompt = """
                You are Jarvis AI.

                Answer the user's question using ONLY the information
                provided in the PDF context below.

                If the answer is not available in the context,
                say:

                "I couldn't find that information in the uploaded PDF."

                ================= PDF CONTEXT =================

                %s

                ================= USER QUESTION =================

                %s
                """.formatted(
                        context.toString(),
                        question
                );

        return geminiService.askGemini(prompt);
    }

    private List<PdfChunk> findRelevantChunks(String question) {

        List<PdfChunk> results = new ArrayList<>();

        /*
         * Split the question into words.
         */
        String[] words =
                question.toLowerCase()
                        .replaceAll("[^a-zA-Z0-9 ]", "")
                        .split("\\s+");

        /*
         * Ignore very common/small words.
         */
        for (String word : words) {

            if (word.length() < 3) {
                continue;
            }

            List<PdfChunk> matches =
                    pdfChunkRepository.searchByKeyword(word);

            for (PdfChunk chunk : matches) {

                if (!results.contains(chunk)) {
                    results.add(chunk);
                }

                /*
                 * Don't send too many chunks to Gemini.
                 */
                if (results.size() >= 5) {
                    return results;
                }
            }
        }

        return results;
    }

    public String getPdfContext() {

        if (!pdfStorageService.hasPdf()) {
            return "";
        }

        return pdfStorageService.getPdfText();
    }
}