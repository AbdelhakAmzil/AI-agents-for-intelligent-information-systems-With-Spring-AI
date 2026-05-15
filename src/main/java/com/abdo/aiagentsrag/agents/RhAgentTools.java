package com.abdo.aiagentsrag.agents;

import com.abdo.aiagentsrag.services.CongeService;
import com.abdo.aiagentsrag.services.EmployeService;
import com.abdo.aiagentsrag.services.ProjetService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
@Slf4j
@SuppressWarnings("unused") // Méthodes appelées dynamiquement par Llama 3 via Tool Calling
public class RhAgentTools {

    private final EmployeService employeService;
    private final CongeService congeService;
    private final ProjetService projetService;

    @Tool(description = """
            Récupère les informations d'un employé (poste, département, date d'embauche, statut).
            Utilise cet outil quand l'utilisateur pose une question sur un employé spécifique.
            Paramètre : matricule de l'employé (ex: EMP001, EMP003).
            """)
    public String getEmployeInfo(String matricule) {
        log.debug("Tool appelé : getEmployeInfo({})", matricule);
        return employeService.buildContextForLlm(matricule);
    }

    @Tool(description = """
            Récupère le solde de congés restants et l'historique des congés d'un employé.
            Utilise cet outil pour toute question sur les congés, jours restants, absences.
            Paramètre : matricule de l'employé (ex: EMP001, EMP003).
            """)
    public String getCongesInfo(String matricule) {
        log.debug("Tool appelé : getCongesInfo({})", matricule);
        return congeService.buildContextForLlm(matricule);
    }

    @Tool(description = """
            Récupère la liste des projets sur lesquels un employé est affecté.
            Utilise cet outil pour les questions sur les projets, affectations, missions.
            Paramètre : matricule de l'employé (ex: EMP001, EMP003).
            """)
    public String getProjetsEmploye(String matricule) {
        log.debug("Tool appelé : getProjetsEmploye({})", matricule);
        return projetService.buildContextForLlm(matricule);
    }

    @Tool(description = """
            Récupère la liste de tous les projets en cours dans l'entreprise.
            Utilise cet outil pour les questions générales sur les projets de l'entreprise,
            le portefeuille projet, les clients, les budgets globaux.
            """)
    public String getTousProjets() {
        log.debug("Tool appelé : getTousProjets()");
        return projetService.buildGlobalContextForLlm();
    }

    @Tool(description = """
            Retourne la date actuelle.
            Utilise cet outil quand l'utilisateur demande la date du jour,
            ou pour calculer des durées (ancienneté, délais de congés, etc.).
            """)
    public String getDateActuelle() {
        log.debug("Tool appelé : getDateActuelle()");
        return "Date actuelle : " + LocalDate.now();
    }

    @Tool(description = """
            Recherche un employé par son nom ou prénom.
            Utilise cet outil quand l'utilisateur mentionne un nom sans préciser le matricule.
            Retourne la liste des employés correspondants avec leurs matricules.
            Paramètre : nom ou prénom à rechercher.
            """)
    public String rechercherEmploye(String nom) {
        log.debug("Tool appelé : rechercherEmploye({})", nom);
        var employes = employeService.rechercher(nom);
        if (employes.isEmpty()) return "Aucun employé trouvé pour : " + nom;

        StringBuilder sb = new StringBuilder("Employés trouvés :\n");
        employes.forEach(e -> sb.append("  - ")
                .append(e.getMatricule()).append(" | ")
                .append(e.getNomComplet()).append(" | ")
                .append(e.getPoste()).append(" | ")
                .append(e.getDepartement()).append("\n"));
        return sb.toString();
    }
}