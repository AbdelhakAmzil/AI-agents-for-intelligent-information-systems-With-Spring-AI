package com.abdo.aiagentsrag.services;

import com.abdo.aiagentsrag.dto.CongeDTO;
import com.abdo.aiagentsrag.dto.SoldeCongeDTO;
import com.abdo.aiagentsrag.entities.Conge;
import com.abdo.aiagentsrag.entities.Employe;
import com.abdo.aiagentsrag.repositories.CongeRepository;
import com.abdo.aiagentsrag.repositories.EmployeRepository;
import com.abdo.aiagentsrag.repositories.SoldeCongeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class CongeService {

    private final CongeRepository congeRepository;
    private final SoldeCongeRepository soldeCongeRepository;
    private final EmployeRepository employeRepository;

    public List<CongeDTO> findByMatricule(String matricule) {
        return congeRepository.findByEmployeMatricule(matricule).stream()
                .map(CongeDTO::from)
                .collect(Collectors.toList());
    }

    public SoldeCongeDTO getSolde(String matricule, int annee) {
        return soldeCongeRepository
                .findByEmployeMatriculeAndAnnee(matricule, annee)
                .map(s -> SoldeCongeDTO.builder()
                        .employeNom(s.getEmploye().getNomComplet())
                        .matricule(matricule)
                        .annee(annee)
                        .joursAcquis(s.getJoursAcquis())
                        .joursPris(s.getJoursPris())
                        .joursRestants(s.getJoursRestants())
                        .build())
                .orElseThrow(() -> new RuntimeException("Solde congé non trouvé pour : " + matricule));
    }

    @Transactional
    public CongeDTO demanderConge(String matricule, Conge.TypeConge type,
                                  LocalDate debut, LocalDate fin, String motif) {
        Employe employe = employeRepository.findByMatricule(matricule)
                .orElseThrow(() -> new RuntimeException("Employé introuvable : " + matricule));

        long nbJours = debut.datesUntil(fin.plusDays(1))
                .filter(d -> d.getDayOfWeek().getValue() <= 5)
                .count();

        Conge conge = Conge.builder()
                .employe(employe)
                .typeConge(type)
                .dateDebut(debut)
                .dateFin(fin)
                .nbJours((int) nbJours)
                .motif(motif)
                .statut(Conge.StatutConge.EN_ATTENTE)
                .build();

        Conge saved = congeRepository.save(conge);
        log.info("Demande de congé #{} créée pour {}", saved.getId(), matricule);
        return CongeDTO.from(saved);
    }

    public String buildContextForLlm(String matricule) {
        int annee = LocalDate.now().getYear();
        StringBuilder sb = new StringBuilder();
        sb.append("=== Congés — ").append(matricule).append(" ===\n");

        soldeCongeRepository.findByEmployeMatriculeAndAnnee(matricule, annee).ifPresent(s ->
                sb.append("Solde ").append(annee).append(" : ")
                        .append(s.getJoursRestants()).append(" j restants / ")
                        .append(s.getJoursAcquis()).append(" acquis (")
                        .append(s.getJoursPris()).append(" pris)\n")
        );

        List<Conge> conges = congeRepository.findByEmployeMatricule(matricule);
        sb.append("Historique :\n");
        conges.forEach(c -> sb.append("  - ")
                .append(c.getTypeConge()).append(" | ")
                .append(c.getDateDebut()).append(" → ").append(c.getDateFin())
                .append(" (").append(c.getNbJours()).append("j) | ")
                .append(c.getStatut()).append("\n"));
        return sb.toString();
    }
}