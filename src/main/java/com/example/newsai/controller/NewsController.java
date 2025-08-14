package com.example.newsai.controller;

import com.example.newsai.dto.ProcessedArticle;
import com.example.newsai.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/news")
public class NewsController {

    @Autowired
    private NewsService newsService;

    @GetMapping("/summarized")
    public ResponseEntity<List<ProcessedArticle>> getSummarizedNews() {
        return ResponseEntity.ok(newsService.getSummarizedNews());
    }
}