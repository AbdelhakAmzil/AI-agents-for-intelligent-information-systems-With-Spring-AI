package com.abdo.aiagentsrag.controllers;

import com.abdo.aiagentsrag.dto.*;
import com.abdo.aiagentsrag.entities.Projet;
import com.abdo.aiagentsrag.services.ProjetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controller 3 — API Projets
 * Frontend → API Gateway → /api/projets → ProjetService → DB
 */
@RestController
@RequestMapping("/api/projets")
@RequiredArgsConstructor
public class ProjetController {

    private final ProjetService projetService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProjetDTO>>> findAll() {
        return ResponseEntity.ok(ApiResponse.ok(projetService.findAll()));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<ApiResponse<List<ProjetDTO>>> findByStatut(
            @PathVariable Projet.StatutProjet statut) {
        return ResponseEntity.ok(ApiResponse.ok(projetService.findByStatut(statut)));
    }

    @GetMapping("/employe/{matricule}")
    public ResponseEntity<ApiResponse<List<ProjetDTO>>> findByEmploye(
            @PathVariable String matricule) {
        return ResponseEntity.ok(ApiResponse.ok(projetService.findByEmployeMatricule(matricule)));
    }
}