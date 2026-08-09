package com.dashboard.personal.dto.dashboard;

import java.math.BigDecimal;

import com.dashboard.personal.entity.Expense;

public interface CategorySpent {
    Expense.Category getCategory();
    BigDecimal getSpent();
}
