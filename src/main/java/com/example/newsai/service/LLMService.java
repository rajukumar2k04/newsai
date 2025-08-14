package com.godigit.newsai.service;

import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;

@Service
public class LLMService {

    private static final String OPENAI_API_KEY = System.getenv("OPENAI_API_KEY"); // set in env
    private static final String OPENAI_URL = "https://api.openai.com/v1/chat/completions";
    private static final String MODEL = "gpt-4o-mini"; // Change if needed

    private final OkHttpClient client = new OkHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    public String summarize(String articleText) throws Exception {
        String prompt = "Summarize this news article in 3-4 sentences:\n\n" + articleText;
        return callOpenAI(prompt);
    }

    public String detectBias(String articleText) throws Exception {
        String prompt = "Analyze the following news article for political or factual bias. " +
                        "Explain in one short paragraph:\n\n" + articleText;
        return callOpenAI(prompt);
    }

    private String callOpenAI(String prompt) throws Exception {
        String jsonRequest = mapper.writeValueAsString(new Object() {
            public final String model = MODEL;
            public final Object[] messages = new Object[] {
                new Object() { public final String role = "user"; public final String content = prompt; }
            };
            public final double temperature = 0.7;
        });

        Request request = new Request.Builder()
                .url(OPENAI_URL)
                .post(RequestBody.create(jsonRequest, MediaType.parse("application/json")))
                .addHeader("Authorization", "Bearer " + OPENAI_API_KEY)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new RuntimeException("OpenAI API error: " + response.body().string());
            }
            String body = response.body().string();
            return mapper.readTree(body)
                    .path("choices").get(0)
                    .path("message").path("content").asText();
        }
    }
}            headers.setContentType(MediaType.APPLICATION_JSON);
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
