package com.dashboard.personal.repository;

import com.dashboard.personal.dto.dashboard.CategorySpent;
import com.dashboard.personal.dto.dashboard.MonthlyExpenseSummary;
import com.dashboard.personal.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    @Query(value = """
        SELECT e
        FROM Expense e
        WHERE e.owner.id = :ownerId
        AND e.expenseDate >= :startDate
        AND e.expenseDate < :endDate
        ORDER BY e.expenseDate DESC
            """)
    List<Expense> findByOwnerIdAndExpenseDateBetween(Long ownerId, LocalDate startDate, LocalDate endDate);

    @Query(value = """
        SELECT
            EXTRACT(YEAR FROM expense_date)::int AS year,
            EXTRACT(MONTH FROM expense_date)::int AS month,
            SUM(amount) AS total
        FROM expense
        WHERE owner_id = :ownerId
        AND expense_date >= :startDate
        AND expense_date < :endDate
        GROUP BY
            EXTRACT(YEAR FROM expense_date),
            EXTRACT(MONTH FROM expense_date)
        ORDER BY
            year,
            month
            """, nativeQuery = true)
    List<MonthlyExpenseSummary> findMonthlySummary(Long ownerId, LocalDate startDate, LocalDate endDate);

    @Query(value = """
            SELECT e.category AS category,
                SUM(e.amount) AS spent
            FROM expense e
            WHERE e.owner_id = :ownerId
            AND e.expense_date >= :startDate
            AND e.expense_date < :endDate
            GROUP BY e.category
            """, nativeQuery = true)
    List<CategorySpent> findCategorySpent(Long ownerId, LocalDate startDate, LocalDate endDate);

}