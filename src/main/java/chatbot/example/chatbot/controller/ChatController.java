package com.example.chatbot.controller;

import com.example.chatbot.dto.ChatRequest;
import com.example.chatbot.dto.ChatResponse;
import com.example.chatbot.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("")
@CrossOrigin(origins = "*")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("✅ Backend is running!");
    }

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        try {
            if (request.getMessage() == null || request.getMessage().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new ChatResponse(false, null, "Message required!"));
            }

            String reply = chatService.generateReply(request.getMessage());
            return ResponseEntity.ok(new ChatResponse(true, reply, null));

        } catch (Exception e) {
            return ResponseEntity.status(500)
                .body(new ChatResponse(false, null, "Error: " + e.getMessage()));
        }
    }
}
