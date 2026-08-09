package com.dashboard.personal.dto.dashboard;

import java.math.BigDecimal;

import com.dashboard.personal.entity.CategoryLimit;
import com.dashboard.personal.entity.CategoryLimit.Category;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryLimitResponse {
    private Long id;
    private Category category;
    private BigDecimal monthlyLimit;

    public static CategoryLimitResponse from (CategoryLimit categoryLimit){
        return CategoryLimitResponse.builder()
            .id(categoryLimit.getId())
            .category(categoryLimit.getCategory())
            .monthlyLimit(categoryLimit.getMonthlyLimit())
            .build();
    }
}
