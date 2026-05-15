package com.abdo.aiagentsrag.repositories;

import com.abdo.aiagentsrag.entities.Employe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeRepository extends JpaRepository<Employe, Long> {

    Optional<Employe> findByMatricule(String matricule);

    Optional<Employe> findByEmail(String email);

    List<Employe> findByDepartementId(Long departementId);

    List<Employe> findByStatut(Employe.StatutEmploye statut);

    @Query("SELECT e FROM Employe e WHERE LOWER(e.nom) LIKE LOWER(CONCAT('%',:nom,'%'))" +
            " OR LOWER(e.prenom) LIKE LOWER(CONCAT('%',:nom,'%'))")
    List<Employe> rechercherParNom(@Param("nom") String nom);

    @Query("SELECT COUNT(e) FROM Employe e WHERE e.departement.id = :deptId AND e.statut = 'ACTIF'")
    long countActifsByDepartement(@Param("deptId") Long deptId);
}

