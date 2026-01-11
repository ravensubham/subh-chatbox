package com.example.chatbot.service;

// import com.google.ai.client.generativeai.GenerativeAI;
// import com.google.ai.client.generativeai.java.GenerativeAIClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    // private GenerativeAIClient client;

    public ChatService() {
        // Get API key from environment variable
        String apiKey = System.getenv("GEMINI_API_KEY");
        
        // If not in env, try default (CHANGE THIS!)
        if (apiKey == null) {
            apiKey = "YOUR_API_KEY_HERE"; // ⚠️ Change this
        }
        
        // this.client = GenerativeAI.client(apiKey);
    }

    public String generateReply(String message) throws Exception {
        // Temporarily return a dummy response since dependency is not available
        return "Hello! This is a dummy response. Please fix the Google AI dependency.";
        /*
        try {
            var response = client.generateContent()
                .fromModel("gemini-1.5-flash")
                .withText(message)
                .generateContent();

            return response.generatedText();

        } catch (Exception e) {
            System.err.println("API Error: " + e.getMessage());
            return "Sorry, I encountered an error: " + e.getMessage();
        }
        */
    }
}