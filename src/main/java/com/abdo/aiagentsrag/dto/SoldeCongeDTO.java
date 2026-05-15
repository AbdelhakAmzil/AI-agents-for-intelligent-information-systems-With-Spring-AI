package com.abdo.aiagentsrag.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class SoldeCongeDTO {
    private String employeNom;
    private String matricule;
    private Integer annee;
    private Integer joursAcquis;
    private Integer joursPris;
    private Integer joursRestants;
}
