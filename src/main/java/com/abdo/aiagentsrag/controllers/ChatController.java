package com.abdo.aiagentsrag.controllers;

import com.abdo.aiagentsrag.agents.RhAgent;
import com.abdo.aiagentsrag.dto.ChatRequest;
import com.abdo.aiagentsrag.dto.ChatResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

/**
 * ChatController — API Gateway du chatbot IntelliRH
 *
 * Frontend Angular → POST /api/chat → RhAgent → Llama3 + RAG + Tools
 *
 * Endpoints :
 *   POST /api/chat          → envoyer un message à l'agent RH
 *   GET  /api/chat/health   → vérifier que Ollama est connecté
 */
@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
@Slf4j
public class ChatController {

    private final RhAgent rhAgent;

    /**
     * Endpoint principal du chatbot.
     * Le frontend Angular envoie un ChatRequest et reçoit un ChatResponse.
     */
    @PostMapping
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {

        // Générer un sessionId si absent (nouvelle conversation)
        if (request.getSessionId() == null || request.getSessionId().isBlank()) {
            request.setSessionId("session-" + UUID.randomUUID().toString().substring(0, 8));
        }

        log.info("POST /api/chat | session={}", request.getSessionId());

        ChatResponse response = rhAgent.chat(request);
        return ResponseEntity.ok(response);
    }

    /**
     * Health check — vérifie que le backend et Ollama sont actifs.
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "app", "IntelliRH",
                "llm", "Llama 3 via Ollama",
                "rag", "pgvector (nomic-embed-text)",
                "version", "1.0.0"
        ));
    }
}