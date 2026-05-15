package com.abdo.aiagentsrag.repositories;

import com.abdo.aiagentsrag.entities.Conge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CongeRepository extends JpaRepository<Conge, Long> {

    List<Conge> findByEmployeId(Long employeId);

    List<Conge> findByEmployeMatricule(String matricule);

    List<Conge> findByStatut(Conge.StatutConge statut);

    @Query("SELECT c FROM Conge c WHERE c.employe.id = :eid AND c.statut = :statut")
    List<Conge> findByEmployeAndStatut(@Param("eid") Long employeId,
                                       @Param("statut") Conge.StatutConge statut);

    @Query("SELECT SUM(c.nbJours) FROM Conge c WHERE c.employe.id = :eid " +
            "AND c.statut = 'APPROUVE' AND YEAR(c.dateDebut) = :annee")
    Integer totalJoursPrisParEmployeEtAnnee(@Param("eid") Long employeId,
                                            @Param("annee") int annee);
}
