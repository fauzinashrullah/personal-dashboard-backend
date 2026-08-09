package com.dashboard.personal.dto.dashboard;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class LimitRequest {
    private BigDecimal monthlyLimit;

}
