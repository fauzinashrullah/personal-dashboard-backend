package com.dashboard.personal.dto.dashboard;

import java.math.BigDecimal;

public interface MonthlyExpenseSummary {
    Integer getYear();
    Integer getMonth();
    BigDecimal getTotal();
}
