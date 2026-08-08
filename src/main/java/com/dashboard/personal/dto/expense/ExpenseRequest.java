package com.dashboard.personal.dto.expense;

import com.dashboard.personal.entity.Expense;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ExpenseRequest {

    @NotBlank
    private String title;

    private Integer quantity;

    private BigDecimal amount;

    private String note;

    private Expense.Category category;

    private LocalDate expenseDate;
}