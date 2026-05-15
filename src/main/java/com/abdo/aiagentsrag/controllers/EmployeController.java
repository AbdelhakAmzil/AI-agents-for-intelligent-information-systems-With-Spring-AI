package com.abdo.aiagentsrag.controllers;

import com.abdo.aiagentsrag.dto.*;
import com.abdo.aiagentsrag.services.EmployeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller 1 — API Employés
 * Frontend → API Gateway → /api/employes → EmployeService → DB
 */
@RestController
@RequestMapping("/api/employes")
@RequiredArgsConstructor
public class EmployeController {

    private final EmployeService employeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeDTO>>> findAll() {
        return ResponseEntity.ok(ApiResponse.ok(employeService.findAll()));
    }

    @GetMapping("/{matricule}")
    public ResponseEntity<ApiResponse<EmployeDTO>> findByMatricule(
            @PathVariable String matricule) {
        return ResponseEntity.ok(ApiResponse.ok(employeService.findByMatricule(matricule)));
    }

    @GetMapping("/recherche")
    public ResponseEntity<ApiResponse<List<EmployeDTO>>> rechercher(
            @RequestParam String q) {
        return ResponseEntity.ok(ApiResponse.ok(employeService.rechercher(q)));
    }

    @GetMapping("/departement/{deptId}")
    public ResponseEntity<ApiResponse<List<EmployeDTO>>> findByDepartement(
            @PathVariable Long deptId) {
        return ResponseEntity.ok(ApiResponse.ok(employeService.findByDepartement(deptId)));
    }
}