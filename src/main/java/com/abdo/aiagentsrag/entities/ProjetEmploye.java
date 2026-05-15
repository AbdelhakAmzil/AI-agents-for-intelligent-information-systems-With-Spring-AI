package com.abdo.aiagentsrag.entities;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "projet_employe",
        uniqueConstraints = @UniqueConstraint(columnNames = {"projet_id", "employe_id"}))
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjetEmploye {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "projet_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Projet projet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employe_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Employe employe;

    @Column(name = "role_projet")
    private String roleProjet;

    /** Pourcentage d'affectation (0-100) */
    @Column(name = "taux_affectation")
    private Integer tauxAffectation;
}