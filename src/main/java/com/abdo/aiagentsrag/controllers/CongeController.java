package com.abdo.aiagentsrag.controllers;

import com.abdo.aiagentsrag.dto.*;
import com.abdo.aiagentsrag.entities.Conge;
import com.abdo.aiagentsrag.services.CongeService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * Controller 2 — API Congés
 * Frontend → API Gateway → /api/conges → CongeService → DB
 */
@RestController
@RequestMapping("/api/conges")
@RequiredArgsConstructor
public class CongeController {

    private final CongeService congeService;

    @GetMapping("/employe/{matricule}")
    public ResponseEntity<ApiResponse<List<CongeDTO>>> findByMatricule(
            @PathVariable String matricule) {
        return ResponseEntity.ok(ApiResponse.ok(congeService.findByMatricule(matricule)));
    }

    @GetMapping("/solde/{matricule}")
    public ResponseEntity<ApiResponse<SoldeCongeDTO>> getSolde(
            @PathVariable String matricule,
            @RequestParam(defaultValue = "2025") int annee) {
        return ResponseEntity.ok(ApiResponse.ok(congeService.getSolde(matricule, annee)));
    }

    @PostMapping("/demande")
    public ResponseEntity<ApiResponse<CongeDTO>> demanderConge(
            @RequestBody DemandeCongeRequest req) {
        CongeDTO result = congeService.demanderConge(
                req.getMatricule(), req.getTypeConge(),
                req.getDateDebut(), req.getDateFin(), req.getMotif());
        return ResponseEntity.ok(ApiResponse.ok(result, "Demande enregistrée"));
    }

    @Data
    static class DemandeCongeRequest {
        private String matricule;
        private Conge.TypeConge typeConge;
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        private LocalDate dateDebut;
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        private LocalDate dateFin;
        private String motif;
    }
}