package com.jarvis.jarvisai.pdf.service;

import org.springframework.stereotype.Service;

@Service
public class PdfStorageService {

    private String pdfText;

    public void savePdfText(String text) {
        this.pdfText = text;
    }

    public String getPdfText() {
        return pdfText;
    }

    public boolean hasPdf() {
        return pdfText != null && !pdfText.isBlank();
    }

    public void clear() {
        pdfText = null;
    }
}