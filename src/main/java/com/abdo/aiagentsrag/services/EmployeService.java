package com.abdo.aiagentsrag.services;

import com.abdo.aiagentsrag.dto.*;
import com.abdo.aiagentsrag.entities.Employe;
import com.abdo.aiagentsrag.repositories.EmployeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service 1 — Gestion des employés
 * Controller 1 → EmployeService → EmployeRepository → PostgreSQL
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class EmployeService {

    private final EmployeRepository employeRepository;

    public List<EmployeDTO> findAll() {
        return employeRepository.findAll().stream()
                .map(EmployeDTO::from)
                .collect(Collectors.toList());
    }

    public EmployeDTO findByMatricule(String matricule) {
        return employeRepository.findByMatricule(matricule)
                .map(EmployeDTO::from)
                .orElseThrow(() -> new RuntimeException("Employé introuvable : " + matricule));
    }

    public List<EmployeDTO> findByDepartement(Long deptId) {
        return employeRepository.findByDepartementId(deptId).stream()
                .map(EmployeDTO::from)
                .collect(Collectors.toList());
    }

    public List<EmployeDTO> rechercher(String nom) {
        return employeRepository.rechercherParNom(nom).stream()
                .map(EmployeDTO::from)
                .collect(Collectors.toList());
    }

    /**
     * Construit un contexte textuel structuré pour le LLM.
     * Utilisé par les agents IA pour enrichir le prompt.
     */
    public String buildContextForLlm(String matricule) {
        return employeRepository.findByMatricule(matricule).map(e -> {
            StringBuilder sb = new StringBuilder();
            sb.append("=== Fiche Employé ===\n");
            sb.append("Matricule  : ").append(e.getMatricule()).append("\n");
            sb.append("Nom complet: ").append(e.getNomComplet()).append("\n");
            sb.append("Poste      : ").append(e.getPoste()).append("\n");
            sb.append("Département: ").append(
                    e.getDepartement() != null ? e.getDepartement().getNom() : "N/A").append("\n");
            sb.append("Embauche   : ").append(e.getDateEmbauche()).append("\n");
            sb.append("Statut     : ").append(e.getStatut()).append("\n");
            return sb.toString();
        }).orElse("Employé introuvable : " + matricule);
    }

    public Employe getEntityByMatricule(String matricule) {
        return employeRepository.findByMatricule(matricule)
                .orElseThrow(() -> new RuntimeException("Employé introuvable : " + matricule));
    }
}