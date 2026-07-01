package br.com.orcaflow.api.controller;

import br.com.orcaflow.api.dto.BudgetRequest;
import br.com.orcaflow.api.dto.BudgetResponse;
import br.com.orcaflow.api.dto.BudgetStatusRequest;
import br.com.orcaflow.api.service.BudgetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/budgets")
public class BudgetController {
    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @GetMapping
    public ResponseEntity<List<BudgetResponse>> list() {
        return ResponseEntity.ok(budgetService.list());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BudgetResponse> get(@PathVariable UUID id) {
        return ResponseEntity.ok(budgetService.get(id));
    }

    @PostMapping
    public ResponseEntity<BudgetResponse> create(@Valid @RequestBody BudgetRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(budgetService.create(request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<BudgetResponse> updateStatus(@PathVariable UUID id, @Valid @RequestBody BudgetStatusRequest request) {
        return ResponseEntity.ok(budgetService.updateStatus(id, request));
    }
}
