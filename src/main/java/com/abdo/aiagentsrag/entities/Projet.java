package com.abdo.aiagentsrag.entities;


import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "projet")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Projet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(unique = true, length = 20)
    private String code;

    private LocalDate dateDebut;
    private LocalDate dateFinPrevue;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private StatutProjet statut = StatutProjet.EN_COURS;

    @Column(precision = 12, scale = 2)
    private BigDecimal budget;

    private String client;

    @OneToMany(mappedBy = "projet", fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<ProjetEmploye> affectations;

    public enum StatutProjet {
        EN_COURS, TERMINE, SUSPENDU, PLANIFIE
    }
}