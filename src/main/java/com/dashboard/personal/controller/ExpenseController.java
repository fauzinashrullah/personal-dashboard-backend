package com.dashboard.personal.controller;

import com.dashboard.personal.dto.expense.ExpenseRequest;
import com.dashboard.personal.dto.expense.ExpenseResponse;
import com.dashboard.personal.security.UserPrincipal;
import com.dashboard.personal.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @GetMapping
    public ResponseEntity<List<ExpenseResponse>> getExpenses(@AuthenticationPrincipal UserPrincipal principal, @RequestParam int year, @RequestParam int month) {
        return ResponseEntity.ok(expenseService.getExpenses(principal.getId(), year, month));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponse> getExpense(@AuthenticationPrincipal UserPrincipal principal,
                                                 @PathVariable Long id) {
        return ResponseEntity.ok(expenseService.getExpense(principal.getId(), id));
    }

    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(@AuthenticationPrincipal UserPrincipal principal,
                                                    @Valid @RequestBody ExpenseRequest request) {
        ExpenseResponse response = expenseService.createExpense(principal.getId(), principal.getUser(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponse> updateExpense(@AuthenticationPrincipal UserPrincipal principal,
                                                    @PathVariable Long id,
                                                    @Valid @RequestBody ExpenseRequest request) {
        return ResponseEntity.ok(expenseService.updateExpense(principal.getId(), id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@AuthenticationPrincipal UserPrincipal principal,
                                            @PathVariable Long id) {
        expenseService.deleteExpense(principal.getId(), id);
        return ResponseEntity.noContent().build();
    }
}