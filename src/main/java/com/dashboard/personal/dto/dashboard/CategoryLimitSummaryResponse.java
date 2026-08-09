package com.dashboard.personal.dto.dashboard;

import java.math.BigDecimal;

import com.dashboard.personal.entity.Expense;

public record CategoryLimitSummaryResponse(
    Expense.Category category,
    BigDecimal limit,
    BigDecimal spent
) {
    
}
