package com.abdo.aiagentsrag.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "solde_conge",
        uniqueConstraints = @UniqueConstraint(columnNames = {"employe_id", "annee"}))
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SoldeConge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employe_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Employe employe;

    private Integer annee;
    private Integer joursAcquis;
    private Integer joursPris;
    private Integer joursRestants;
}
