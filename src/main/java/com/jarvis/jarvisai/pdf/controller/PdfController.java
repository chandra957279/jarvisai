package com.jarvis.jarvisai.pdf.controller;

import java.io.IOException;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.jarvis.jarvisai.pdf.dto.PdfAnswerResponse;
import com.jarvis.jarvisai.pdf.dto.PdfQuestionRequest;
import com.jarvis.jarvisai.pdf.dto.PdfResponse;
import com.jarvis.jarvisai.pdf.service.PdfChatService;
import com.jarvis.jarvisai.pdf.service.PdfService;

@RestController
@RequestMapping("/pdf")
public class PdfController {

    private final PdfService pdfService;
    private final PdfChatService pdfChatService;

    public PdfController(
            PdfService pdfService,
            PdfChatService pdfChatService) {

        this.pdfService = pdfService;
        this.pdfChatService = pdfChatService;
    }

    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public PdfResponse uploadPdf(
            @RequestParam("file") MultipartFile file)
            throws IOException {

        String text = pdfService.extractPdfText(file);

        return new PdfResponse(text);
    }

    @PostMapping("/chat")
    public PdfAnswerResponse chatWithPdf(
            @RequestBody PdfQuestionRequest request) {

        String answer =
                pdfChatService.askQuestion(request.getQuestion());

        return new PdfAnswerResponse(answer);
    }
}