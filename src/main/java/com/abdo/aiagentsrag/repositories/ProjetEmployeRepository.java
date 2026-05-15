package com.abdo.aiagentsrag.repositories;

import com.abdo.aiagentsrag.entities.ProjetEmploye;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjetEmployeRepository extends JpaRepository<ProjetEmploye, Long> {

    List<ProjetEmploye> findByProjetId(Long projetId);

    List<ProjetEmploye> findByEmployeId(Long employeId);

    @Query("SELECT pe FROM ProjetEmploye pe WHERE pe.employe.matricule = :m")
    List<ProjetEmploye> findByEmployeMatricule(@Param("m") String matricule);
}
