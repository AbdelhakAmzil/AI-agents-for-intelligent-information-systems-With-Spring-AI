package com.abdo.aiagentsrag.dto;

import com.abdo.aiagentsrag.entities.Projet;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class ProjetDTO {
    private Long id;
    private String nom;
    private String code;
    private LocalDate dateDebut;
    private LocalDate dateFinPrevue;
    private Projet.StatutProjet statut;
    private BigDecimal budget;
    private String client;
    private int nbMembres;

    public static ProjetDTO from(Projet p) {
        return ProjetDTO.builder()
                .id(p.getId())
                .nom(p.getNom())
                .code(p.getCode())
                .dateDebut(p.getDateDebut())
                .dateFinPrevue(p.getDateFinPrevue())
                .statut(p.getStatut())
                .budget(p.getBudget())
                .client(p.getClient())
                .nbMembres(p.getAffectations() != null ? p.getAffectations().size() : 0)
                .build();
    }
}
