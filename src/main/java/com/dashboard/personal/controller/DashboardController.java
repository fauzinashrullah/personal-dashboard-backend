package com.dashboard.personal.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dashboard.personal.dto.dashboard.CategoryLimitSummaryResponse;
import com.dashboard.personal.dto.dashboard.MonthlyExpenseSummary;
import com.dashboard.personal.security.UserPrincipal;
import com.dashboard.personal.service.DashboardService;

import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    
    private final DashboardService dashboardService;

    @GetMapping("/category-limits")
    public ResponseEntity<List<CategoryLimitSummaryResponse>> getLimits(@AuthenticationPrincipal UserPrincipal principal ) {
        return ResponseEntity.ok(dashboardService.getCategoryLimits(principal.getId()));
    }
    
    @PutMapping("/category-limits/{id}")
    public ResponseEntity<CategoryLimitSummaryResponse> updateLimit(@PathVariable Long id, @RequestBody BigDecimal monthlyLimit, @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(dashboardService.updateLimit(principal.getId(), id, monthlyLimit));
    }

    @GetMapping("/summary")
    public ResponseEntity<List<MonthlyExpenseSummary>> getSummary(@AuthenticationPrincipal UserPrincipal principal) {
        
        return ResponseEntity.ok(dashboardService.getSummaries(principal.getId()));
    }
    
}
