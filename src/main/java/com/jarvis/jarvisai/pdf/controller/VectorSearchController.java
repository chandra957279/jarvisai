package com.jarvis.jarvisai.pdf.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jarvis.jarvisai.pdf.rag.VectorSearchService;

@RestController
@RequestMapping("/vector-search")
public class VectorSearchController {

    private final VectorSearchService vectorSearchService;

    public VectorSearchController(
            VectorSearchService vectorSearchService) {

        this.vectorSearchService = vectorSearchService;
    }

    @GetMapping
    public List<Map<String, Object>> search(
            @RequestParam String question) {

        return vectorSearchService.search(
                question,
                3
        );
    }
}