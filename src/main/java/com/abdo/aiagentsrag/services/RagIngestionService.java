package com.abdo.aiagentsrag.services;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RagIngestionService implements ApplicationRunner {

    private final VectorStore vectorStore;

    @Value("classpath:static/politique-rh.txt")
    private Resource politiqueRhResource;

    @Value("${intellirh.rag.chunk-size:800}")
    private int chunkSize;

    @Value("${intellirh.rag.chunk-overlap:100}")
    private int chunkOverlap;

    @Override
    public void run(@NonNull ApplicationArguments args) {
        log.info("=== IntelliRH RAG — Démarrage de l'ingestion ===");
        try {
            ingestDocument(politiqueRhResource, "politique-rh");
            log.info("=== Ingestion RAG terminée avec succès ===");
        } catch (Exception e) {
            log.error("Erreur lors de l'ingestion RAG : {}", e.getMessage());
        }
    }

    @SuppressWarnings("SameParameterValue")
    private void ingestDocument(Resource resource, String sourceTag) {
        log.info("Ingestion du document : {}", resource.getFilename());

        // 1. Lire le document
        TextReader reader = new TextReader(resource);
        reader.getCustomMetadata().put("source", sourceTag);
        reader.getCustomMetadata().put("type", "politique-rh");
        List<Document> documents = reader.get();

        // 2. Découper en chunks — ✅ Spring AI 2.x : builder pattern
        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(chunkSize)
                .withMinChunkSizeChars(chunkOverlap)
                .withKeepSeparator(true)
                .build();

        List<Document> chunks = splitter.apply(documents);
        log.info("Document découpé en {} chunks", chunks.size());

        // 3. Vectoriser et stocker dans pgvector
        vectorStore.add(chunks);
        log.info("✓ {} chunks indexés dans pgvector pour '{}'", chunks.size(), sourceTag);
    }

    // ✅ @SuppressWarnings car appelé dynamiquement (pas depuis le code Java)
    @SuppressWarnings("unused")
    public void ingestTexte(String contenu, String source) {
        Document doc = new Document(contenu);
        doc.getMetadata().put("source", source);

        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(chunkSize)
                .withMinChunkSizeChars(chunkOverlap)
                .withKeepSeparator(true)
                .build();

        List<Document> chunks = splitter.apply(List.of(doc));
        vectorStore.add(chunks);
        log.info("✓ {} chunks indexés pour '{}'", chunks.size(), source);
    }
}