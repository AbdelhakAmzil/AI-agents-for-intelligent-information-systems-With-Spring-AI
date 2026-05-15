package com.abdo.aiagentsrag.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "conge")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Conge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employe_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Employe employe;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_conge")
    private TypeConge typeConge;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin", nullable = false)
    private LocalDate dateFin;

    @Column(name = "nb_jours")
    private Integer nbJours;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private StatutConge statut = StatutConge.EN_ATTENTE;

    private String motif;

    public enum TypeConge {
        ANNUEL, MALADIE, MATERNITE, PATERNITE, RTT, SANS_SOLDE, EXCEPTIONNEL
    }

    public enum StatutConge {
        EN_ATTENTE, APPROUVE, REFUSE, ANNULE
    }
}