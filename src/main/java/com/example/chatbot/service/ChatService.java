package com.example.chatbot.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class ChatService {

    private final WebClient webClient;
    private final ObjectMapper objectMapper;
    private final String apiKey;

    public ChatService() {
        // Get API key from environment variable, or use default
        this.apiKey = System.getenv("GEMINI_API_KEY") != null ? System.getenv("GEMINI_API_KEY")
                : "AIzaSyBeVtmTiOoGukqF7kkFu8mCepNn-EzXNuk";

        this.webClient = WebClient.builder()
                .baseUrl("https://generativelanguage.googleapis.com")
                .build();
        this.objectMapper = new ObjectMapper();
    }

    public String generateReply(String message) throws Exception {
        try {
            String requestBody = """
                    {
                        "contents": [{
                            "parts": [{
                                "text": "%s"
                            }]
                        }]
                    }
                    """.formatted(message);

            String response = webClient.post()
                    .uri("/v1beta/models/gemini-1.5-flash:generateContent?key=" + apiKey)
                    .header("Content-Type", "application/json")
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            // Parse the response
            JsonNode jsonNode = objectMapper.readTree(response);
            return jsonNode.path("candidates").get(0).path("content").path("parts").get(0).path("text").asText();

        } catch (WebClientResponseException e) {
            System.err.println("API Error: " + e.getMessage());
            return "Sorry, I encountered an error: " + e.getMessage();
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            return "Sorry, I encountered an error: " + e.getMessage();
        }
    }
}
