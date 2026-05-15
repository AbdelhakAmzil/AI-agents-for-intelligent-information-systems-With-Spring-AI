package com.abdo.aiagentsrag.entities;


import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "employe")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String matricule;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false, unique = true)
    private String email;

    private String poste;

    @Column(precision = 10, scale = 2)
    private BigDecimal salaire;

    private LocalDate dateEmbauche;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private StatutEmploye statut = StatutEmploye.ACTIF;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "departement_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Departement departement;

    @OneToMany(mappedBy = "employe", fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Conge> conges;

    @OneToOne(mappedBy = "employe", fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private SoldeConge soldeConge;

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    public enum StatutEmploye {
        ACTIF, INACTIF, SUSPENDU
    }
}