package com.abdo.aiagentsrag.dto;

import com.abdo.aiagentsrag.entities.Conge;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data @Builder
public class CongeDTO {
    private Long id;
    private String employeNom;
    private String employeMatricule;
    private Conge.TypeConge typeConge;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Integer nbJours;
    private Conge.StatutConge statut;
    private String motif;

    public static CongeDTO from(Conge c) {
        return CongeDTO.builder()
                .id(c.getId())
                .employeNom(c.getEmploye().getNomComplet())
                .employeMatricule(c.getEmploye().getMatricule())
                .typeConge(c.getTypeConge())
                .dateDebut(c.getDateDebut())
                .dateFin(c.getDateFin())
                .nbJours(c.getNbJours())
                .statut(c.getStatut())
                .motif(c.getMotif())
                .build();
    }
}
