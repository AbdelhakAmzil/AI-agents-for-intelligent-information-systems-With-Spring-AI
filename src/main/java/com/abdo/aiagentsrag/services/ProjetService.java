package com.abdo.aiagentsrag.services;

import com.abdo.aiagentsrag.dto.*;
import com.abdo.aiagentsrag.entities.Projet;
import com.abdo.aiagentsrag.repositories.ProjetRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service 3 — Gestion des projets
 * Controller 3 → ProjetService → ProjetRepository → PostgreSQL
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class ProjetService {

    private final ProjetRepository projetRepository;

    public List<ProjetDTO> findAll() {
        return projetRepository.findAll().stream()
                .map(ProjetDTO::from)
                .collect(Collectors.toList());
    }

    public List<ProjetDTO> findByStatut(Projet.StatutProjet statut) {
        return projetRepository.findByStatut(statut).stream()
                .map(ProjetDTO::from)
                .collect(Collectors.toList());
    }

    public List<ProjetDTO> findByEmployeMatricule(String matricule) {
        return projetRepository.findByEmployeMatricule(matricule).stream()
                .map(ProjetDTO::from)
                .collect(Collectors.toList());
    }

    /** Contexte projets d'un employé pour le LLM */
    public String buildContextForLlm(String matricule) {
        List<Projet> projets = projetRepository.findByEmployeMatricule(matricule);
        if (projets.isEmpty()) return "Aucun projet affecté à " + matricule + ".";

        StringBuilder sb = new StringBuilder();
        sb.append("=== Projets — ").append(matricule).append(" ===\n");
        projets.forEach(p -> sb.append("  - ")
                .append(p.getNom()).append(" [").append(p.getCode()).append("] ")
                .append("| ").append(p.getStatut())
                .append(" | Client: ").append(p.getClient())
                .append(" | Fin: ").append(p.getDateFinPrevue()).append("\n"));
        return sb.toString();
    }

    /** Contexte global tous projets pour le LLM */
    public String buildGlobalContextForLlm() {
        StringBuilder sb = new StringBuilder("=== Projets de l'entreprise ===\n");
        projetRepository.findAll().forEach(p -> sb.append("  - ")
                .append(p.getNom()).append(" (").append(p.getStatut()).append(")")
                .append(" budget: ").append(p.getBudget()).append(" MAD")
                .append(" | ").append(p.getClient()).append("\n"));
        return sb.toString();
    }
}