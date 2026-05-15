package com.abdo.aiagentsrag.repositories;

import com.abdo.aiagentsrag.entities.Projet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjetRepository extends JpaRepository<Projet, Long> {

    List<Projet> findByStatut(Projet.StatutProjet statut);

    Optional<Projet> findByCode(String code);

    @Query("SELECT p FROM Projet p JOIN p.affectations a WHERE a.employe.matricule = :matricule")
    List<Projet> findByEmployeMatricule(@Param("matricule") String matricule);

    @Query("SELECT p FROM Projet p JOIN p.affectations a WHERE a.employe.matricule = :matricule")
    List<Projet> findProjetsByEmployeMatricule(@Param("matricule") String matricule);
}