package com.abdo.aiagentsrag.repositories;

import com.abdo.aiagentsrag.entities.SoldeConge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SoldeCongeRepository extends JpaRepository<SoldeConge, Long> {

    Optional<SoldeConge> findByEmployeIdAndAnnee(Long employeId, Integer annee);

    Optional<SoldeConge> findByEmployeMatriculeAndAnnee(String matricule, Integer annee);
}
