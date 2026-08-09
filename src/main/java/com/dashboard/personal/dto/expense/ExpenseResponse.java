package com.dashboard.personal.dto.expense;

import com.dashboard.personal.entity.Expense;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseResponse {
    private Long id;
    private String title;
    private Integer quantity;
    private BigDecimal amount;
    private BigDecimal unitPrice;
    private String note;
    private Expense.Category category;
    private LocalDate expenseDate;
    private Instant createdAt;
    private Instant updatedAt;

    public static ExpenseResponse from(Expense expense) {
        BigDecimal unitPrice = BigDecimal.ZERO;

        if (expense.getQuantity() != null && expense.getQuantity() > 0) {
            unitPrice = expense.getAmount()
                    .divide(
                            BigDecimal.valueOf(expense.getQuantity()),
                            2,
                            RoundingMode.HALF_UP);
        }
        return ExpenseResponse.builder()
                .id(expense.getId())
                .title(expense.getTitle())
                .quantity(expense.getQuantity())
                .amount(expense.getAmount())
                .unitPrice(unitPrice)
                .note(expense.getNote())
                .category(expense.getCategory())
                .expenseDate(expense.getExpenseDate())
                .createdAt(expense.getCreatedAt())
                .updatedAt(expense.getUpdatedAt())
                .build();
    }

}
