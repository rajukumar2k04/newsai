package com.godigit.newsai.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.HashMap;
import java.util.Map;

@Service
public class LLMService {

    private final String OPENAI_API_KEY = "YOUR_OPENAI_API_KEY"; // put your key here
    private final String OPENAI_API_URL = "https://api.openai.com/v1/chat/completions";

    public String summarize(String content) {
        String prompt = "Summarize the following news article in 3-4 sentences:\n\n" + content;
        return callOpenAI(prompt);
    }

    public String detectBias(String content) {
        String prompt = "Analyze the following news text and describe any political or ideological bias you find:\n\n" + content;
        return callOpenAI(prompt);
    }

    private String callOpenAI(String prompt) {
        try {
            RestTemplate restTemplate = new RestTemplate();

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "gpt-3.5-turbo");
            requestBody.put("messages", new Object[]{
                Map.of("role", "system", "content", "You are a helpful AI assistant."),
                Map.of("role", "user", "content", prompt)
            });

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(OPENAI_API_KEY);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<Map> response = restTemplate.exchange(
                    OPENAI_API_URL,
                    HttpMethod.POST,
                    entity,
                    Map.class
            );

            Map<String, Object> responseBody = response.getBody();
            if (responseBody != null && responseBody.containsKey("choices")) {
                Object choiceObj = ((java.util.List<?>) responseBody.get("choices")).get(0);
                Map<String, Object> choice = (Map<String, Object>) choiceObj;
                Map<String, Object> message = (Map<String, Object>) choice.get("message");
                return message.get("content").toString().trim();
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "Error: Unable to get response from LLM API.";
        }
        return "No response.";
    }
}            // Prepare headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            // Send request
            ResponseEntity<Map> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    Map.class
            );

            // Parse response
            Map<String, Object> responseBody = response.getBody();
            if (responseBody != null && responseBody.containsKey("choices")) {
                Object choices = responseBody.get("choices");
                if (choices instanceof java.util.List && !((java.util.List<?>) choices).isEmpty()) {
                    Map<?, ?> choice = (Map<?, ?>) ((java.util.List<?>) choices).get(0);
                    Map<?, ?> messageMap = (Map<?, ?>) choice.get("message");
                    if (messageMap != null && messageMap.containsKey("content")) {
                        return messageMap.get("content").toString().trim();
                    }
                }
            }
            return "No summary generated.";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error generating summary: " + e.getMessage();
        }
    }
                            }
