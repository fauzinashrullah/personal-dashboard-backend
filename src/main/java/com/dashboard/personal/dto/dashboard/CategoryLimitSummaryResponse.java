package com.dashboard.personal.dto.dashboard;

import java.math.BigDecimal;

import com.dashboard.personal.entity.Expense;

public record CategoryLimitSummaryResponse(
    Long id,
    Expense.Category category,
    BigDecimal monthlyLimit,
    BigDecimal spent
) {
    
}
