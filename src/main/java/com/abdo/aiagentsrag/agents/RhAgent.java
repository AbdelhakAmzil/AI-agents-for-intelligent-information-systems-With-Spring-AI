package com.abdo.aiagentsrag.agents;

import com.abdo.aiagentsrag.dto.ChatRequest;
import com.abdo.aiagentsrag.dto.ChatResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class RhAgent {

    private final ChatClient chatClient;

    private static final String SYSTEM_PROMPT = """
            Tu es IntelliRH, un assistant RH intelligent pour une entreprise marocaine.
            Tu réponds aux questions des employés concernant :
            - Leurs congés (solde, historique, demandes)
            - Les politiques RH de l'entreprise (règles, procédures)
            - Leurs projets et affectations
            - Les informations sur les employés
            
            Règles importantes :
            1. Réponds TOUJOURS en français.
            2. Utilise les outils disponibles pour récupérer les données réelles de la base.
            3. Consulte la base de connaissances (RAG) pour les questions sur les politiques RH.
            4. Sois précis, concis et professionnel.
            5. Si tu ne trouves pas l'information, dis-le clairement.
            6. Ne communique JAMAIS les salaires d'autres employés.
            7. Pour les demandes de congés, explique la procédure et dirige vers le portail RH.
            
            Contexte entreprise : IntelliRH — Système d'information RH intelligent.
            """;

    public RhAgent(ChatClient.Builder builder,
                   ChatMemory chatMemory,
                   VectorStore vectorStore,
                   RhAgentTools tools) {

        this.chatClient = builder
                .defaultSystem(SYSTEM_PROMPT)
                .defaultTools(tools)
                .defaultAdvisors(
                        QuestionAnswerAdvisor.builder(vectorStore)
                                .searchRequest(SearchRequest.builder()
                                        .topK(5)
                                        .similarityThreshold(0.5)
                                        .build())
                                .build(),

                        // ✅ Spring AI 2.x — builder pattern
                        MessageChatMemoryAdvisor.builder(chatMemory).build()
                )
                .build();
    }

    public ChatResponse chat(ChatRequest request) {
        long start = System.currentTimeMillis();

        log.info("RhAgent | session={} | matricule={} | message={}",
                request.getSessionId(),
                request.getEmployeMatricule(),
                request.getMessage());

        String messageEnrichi = buildUserMessage(request);

        try {
            String reponse = chatClient.prompt()
                    .user(messageEnrichi)
                    // ✅ ChatMemory.CONVERSATION_ID (pas CHAT_MEMORY_CONVERSATION_ID_KEY)
                    .advisors(a -> a.param(
                            ChatMemory.CONVERSATION_ID,
                            request.getSessionId()))
                    .call()
                    .content();

            long duree = System.currentTimeMillis() - start;
            log.info("RhAgent | Réponse générée en {}ms", duree);

            return ChatResponse.builder()
                    .content(reponse)
                    .agentUsed("RhAgent-Llama3")
                    .sessionId(request.getSessionId())
                    .processingTimeMs(duree)
                    .build();

        } catch (Exception e) {
            log.error("RhAgent | Erreur : {}", e.getMessage());
            return ChatResponse.builder()
                    .content("Désolé, une erreur est survenue. Veuillez réessayer.")
                    .agentUsed("RhAgent-Llama3")
                    .sessionId(request.getSessionId())
                    .processingTimeMs(System.currentTimeMillis() - start)
                    .build();
        }
    }

    private String buildUserMessage(ChatRequest request) {
        if (request.getEmployeMatricule() == null
                || request.getEmployeMatricule().isBlank()) {
            return request.getMessage();
        }
        return String.format(
                "[Employé connecté : %s]\n%s",
                request.getEmployeMatricule(),
                request.getMessage()
        );
    }
}