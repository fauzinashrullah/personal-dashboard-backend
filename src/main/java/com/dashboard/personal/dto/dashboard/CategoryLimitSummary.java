package com.dashboard.personal.dto.dashboard;

import java.math.BigDecimal;

public interface CategoryLimitSummary {
    String getCategory();
    BigDecimal getLimit();
    BigDecimal getSpent();
}
