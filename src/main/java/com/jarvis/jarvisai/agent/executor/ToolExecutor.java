package com.jarvis.jarvisai.agent.executor;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jarvis.jarvisai.ai.service.GeminiService;
import com.jarvis.jarvisai.pdf.service.PdfChatService;
import com.jarvis.jarvisai.search.service.SearchService;

@Service
public class ToolExecutor {

    private final PdfChatService pdfChatService;
    private final SearchService searchService;
    private final GeminiService geminiService;

    public ToolExecutor(
            PdfChatService pdfChatService,
            SearchService searchService,
            GeminiService geminiService) {

        this.pdfChatService = pdfChatService;
        this.searchService = searchService;
        this.geminiService = geminiService;
    }

    public String execute(List<String> tools, String question) {

        StringBuilder context = new StringBuilder();

        for (String tool : tools) {

            switch (tool.toUpperCase()) {

                case "PDF":

                    context.append("===== PDF =====\n");
                    context.append(pdfChatService.getPdfContext());
                    context.append("\n\n");

                    break;

                case "SEARCH":

                    context.append("===== INTERNET =====\n");
                    context.append(searchService.searchContext(question));
                    context.append("\n\n");

                    break;
            }
        }

        String prompt = """
You are Jarvis AI.

Answer the user's question using ONLY the context below.

If the context is insufficient, clearly say so.

Question:
%s

Context:

%s
""".formatted(question, context.toString());

        return geminiService.askGemini(prompt);
    }
}