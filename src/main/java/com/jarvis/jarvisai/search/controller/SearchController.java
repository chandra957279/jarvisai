package com.jarvis.jarvisai.search.controller;

import org.springframework.web.bind.annotation.*;

import com.jarvis.jarvisai.search.dto.SearchRequest;
import com.jarvis.jarvisai.search.dto.SearchResponse;
import com.jarvis.jarvisai.search.service.SearchService;

@RestController
@RequestMapping("/search")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @PostMapping
    public SearchResponse search(
            @RequestBody SearchRequest request) {

        String answer = searchService.search(request.getQuery());

        return new SearchResponse(answer);
    }
}