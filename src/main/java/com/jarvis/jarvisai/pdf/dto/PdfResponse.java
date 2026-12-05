package com.jarvis.jarvisai.pdf.dto;

public class PdfResponse {

    private String text;

    public PdfResponse() {
    }

    public PdfResponse(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}