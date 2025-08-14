package com.example.newsai.service;

import com.example.newsai.dto.ProcessedArticle;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class NewsService {

    @Value("${news.api.key}")
    private String newsApiKey;

    @Value("${news.api.url}")
    private String newsApiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<ProcessedArticle> getSummarizedNews() {
        String url = newsApiUrl + "?q=India&language=en&sortBy=publishedAt&apiKey=" + newsApiKey;
        Map response = restTemplate.getForObject(url, Map.class);
        List<Map<String, Object>> articles = (List<Map<String, Object>>) response.get("articles");

        List<ProcessedArticle> processedArticles = new ArrayList<>();
        for (Map<String, Object> article : articles) {
            String title = (String) article.get("title");
            String content = (String) article.get("content");
            String source = ((Map<String, Object>) article.get("source")).get("name").toString();

            String summary = llmService.summarize(content);
String biasAnalysis = llmService.detectBias(content);

news.setSummary(summary != null ? summary : "Summary not available");
news.setBiasAnalysis(biasAnalysis != null ? biasAnalysis : "Bias analysis not available");

            ProcessedArticle processed = new ProcessedArticle();
            processed.setTitle(title);
            processed.setSummary(summary);
            processed.setBias(bias);
            processed.setSource(source);

            processedArticles.add(processed);
        }

        return processedArticles;
    }
}
