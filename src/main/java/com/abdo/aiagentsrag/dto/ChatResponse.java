package com.abdo.aiagentsrag.dto;

import java.util.List;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatResponse {
    private String content;
    private String agentUsed;
    private String sessionId;
    private List<String> sources;    // documents RAG utilisés
    private List<String> toolsUsed;
    private long processingTimeMs;
}
