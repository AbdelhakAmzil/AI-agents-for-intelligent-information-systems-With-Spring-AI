package com.abdo.aiagentsrag.dto;

import com.abdo.aiagentsrag.entities.Employe;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

// ── EmployeDTO ────────────────────────────────────────────────────────────────
@Data
@Builder
public class EmployeDTO {
    private Long id;
    private String matricule;
    private String nomComplet;
    private String email;
    private String poste;
    private String departement;
    private LocalDate dateEmbauche;
    private Employe.StatutEmploye statut;

    public static EmployeDTO from(Employe e) {
        return EmployeDTO.builder()
                .id(e.getId())
                .matricule(e.getMatricule())
                .nomComplet(e.getNomComplet())
                .email(e.getEmail())
                .poste(e.getPoste())
                .departement(e.getDepartement() != null ? e.getDepartement().getNom() : null)
                .dateEmbauche(e.getDateEmbauche())
                .statut(e.getStatut())
                .build();
    }
}