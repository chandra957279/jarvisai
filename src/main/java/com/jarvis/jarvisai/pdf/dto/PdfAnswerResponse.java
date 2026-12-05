package com.jarvis.jarvisai.pdf.dto;

public class PdfAnswerResponse {

    private String answer;

    public PdfAnswerResponse(String answer) {
        this.answer = answer;
    }

    public String getAnswer() {
        return answer;
    }
}