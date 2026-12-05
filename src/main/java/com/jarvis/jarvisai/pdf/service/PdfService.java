package com.jarvis.jarvisai.pdf.service;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.jarvis.jarvisai.pdf.entity.PdfChunk;
import com.jarvis.jarvisai.pdf.rag.PdfChunker;
import com.jarvis.jarvisai.pdf.repository.PdfChunkRepository;
import com.jarvis.jarvisai.pdf.util.PdfExtractor;

@Service
public class PdfService {

    private final PdfExtractor pdfExtractor;
    private final PdfStorageService pdfStorageService;
    private final PdfChunker pdfChunker;
    private final PdfChunkRepository pdfChunkRepository;

    public PdfService(
            PdfExtractor pdfExtractor,
            PdfStorageService pdfStorageService,
            PdfChunker pdfChunker,
            PdfChunkRepository pdfChunkRepository) {

        this.pdfExtractor = pdfExtractor;
        this.pdfStorageService = pdfStorageService;
        this.pdfChunker = pdfChunker;
        this.pdfChunkRepository = pdfChunkRepository;
    }

    public String extractPdfText(MultipartFile file) throws IOException {

        // 1. Extract text from PDF
        String text =
                pdfExtractor.extractText(file.getInputStream());

        // 2. Store complete PDF text
        pdfStorageService.savePdfText(text);

        // 3. Split text into chunks
        List<String> chunks =
                pdfChunker.splitIntoChunks(text);

        System.out.println("=================================");
        System.out.println("PDF TEXT LENGTH: " + text.length());
        System.out.println("TOTAL PDF CHUNKS: " + chunks.size());
        System.out.println("=================================");

        // 4. Remove old chunks
        pdfChunkRepository.deleteAll();

        // 5. Save new chunks into MySQL
        for (int i = 0; i < chunks.size(); i++) {

            PdfChunk pdfChunk =
                    new PdfChunk(
                            chunks.get(i),
                            i
                    );

            pdfChunkRepository.save(pdfChunk);

            System.out.println(
                    "Saved chunk " + i +
                    " | length: " +
                    chunks.get(i).length()
            );
        }

        System.out.println("=================================");
        System.out.println("ALL PDF CHUNKS SAVED TO MYSQL");
        System.out.println("=================================");

        return text;
    }
}