package com.godigit.newsai.service;

import com.godigit.newsai.dto.NewsDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class NewsService {

    @Value("${newsapi.key}")
    private String newsApiKey;

    @Value("${openai.key}")
    private String openAiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<NewsDto> fetchAndProcessNews(String topic) {
        List<NewsDto> processedNews = new ArrayList<>();
        String url = "https://newsapi.org/v2/everything?q=" + topic + "&apiKey=" + newsApiKey;

        ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
        List<Map<String, Object>> articles = (List<Map<String, Object>>) response.getBody().get("articles");

        if (articles != null) {
            for (Map<String, Object> article : articles) {
                String title = (String) article.get("title");
                String content = (String) article.get("content");
                String urlToArticle = (String) article.get("url");

                String summary = summarize(title + "\n" + content);
                String bias = detectBias(title + "\n" + content);

                processedNews.add(new NewsDto(title, summary, bias, urlToArticle));
            }
        }

        return processedNews;
    }

    private String summarize(String text) {
        try {
            String prompt = "Summarize the following news article in 3-4 sentences:\n" + text;
            return callOpenAI(prompt);
        } catch (Exception e) {
            return "Summary unavailable.";
        }
    }

    private String detectBias(String text) {
        try {
            String prompt = "Analyze the following news article and detect if it has political or ideological bias. Respond with one of the following: 'Left-leaning', 'Right-leaning', 'Neutral':\n" + text;
            return callOpenAI(prompt);
        } catch (Exception e) {
            return "Bias detection unavailable.";
        }
    }

    private String callOpenAI(String prompt) {
        String apiUrl = "https://api.openai.com/v1/chat/completions";

        Map<String, Object> requestBody = Map.of(
                "model", "gpt-3.5-turbo",
                "messages", List.of(
                        Map.of("role", "system", "content", "You are a helpful assistant."),
                        Map.of("role", "user", "content", prompt)
                ),
                "max_tokens", 150
        );

        ResponseEntity<Map> response = restTemplate.postForEntity(
                apiUrl,
                new org.springframework.http.HttpEntity<>(
                        requestBody,
                        org.springframework.http.HttpHeaders.readOnlyHttpHeaders(
                                new org.springframework.http.HttpHeaders() {{
                                    setBearerAuth(openAiKey);
                                    add("Content-Type", "application/json");
                                }}
                        )
                ),
                Map.class
        );

        Map<String, Object> body = response.getBody();
        if (body != null && body.containsKey("choices")) {
            List<Map<String, Object>> choices = (List<Map<String, Object>>) body.get("choices");
            if (!choices.isEmpty()) {
                Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                return (String) message.get("content");
            }
        }
        return "No response from AI.";
    }
}news.setSummary(summary != null ? summary : "Summary not available");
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
