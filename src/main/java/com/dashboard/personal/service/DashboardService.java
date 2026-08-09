package com.dashboard.personal.service;

import com.dashboard.personal.repository.ExpenseRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dashboard.personal.dto.dashboard.CategoryLimitSummaryResponse;
import com.dashboard.personal.dto.dashboard.CategorySpent;
import com.dashboard.personal.dto.dashboard.CategoryLimitSummary;
import com.dashboard.personal.dto.dashboard.MonthlyExpenseSummary;
import com.dashboard.personal.entity.CategoryLimit;
import com.dashboard.personal.entity.Expense;
import com.dashboard.personal.exception.ResourceNotFoundException;
import com.dashboard.personal.repository.CategoryLimitRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final ExpenseRepository expenseRepository;
    private final CategoryLimitRepository categoryLimitRepository;

    @Transactional(readOnly = true)
    public List<CategoryLimitSummaryResponse> getCategoryLimits(Long ownerId) {
        LocalDate currentMonth = LocalDate.now().withDayOfMonth(1);
        LocalDate nextMonth = currentMonth.plusMonths(1);

        List<CategorySpent> spentList = 
            expenseRepository.findCategorySpent(ownerId, currentMonth, nextMonth);

        Map<Expense.Category, BigDecimal> spentMap =
            spentList.stream()
                .collect(Collectors.toMap(
                    CategorySpent::getCategory,
                    CategorySpent::getSpent
                ));

        return categoryLimitRepository.findByOwnerId(ownerId)
                .stream()
                .map(limit -> new CategoryLimitSummaryResponse(
                    limit.getId(),
                    limit.getCategory(),
                    limit.getMonthlyLimit(),
                    spentMap.getOrDefault(
                        limit.getCategory(), 
                        BigDecimal.ZERO
                    )
                )).toList();
    }

    @Transactional
    public CategoryLimitSummaryResponse updateLimit(Long ownerId, Long limitId, BigDecimal request) {
        CategoryLimit categoryLimit = findOwnedLimit(ownerId, limitId);
        categoryLimit.setMonthlyLimit(request);
        categoryLimitRepository.save(categoryLimit);
        return new CategoryLimitSummaryResponse(categoryLimit.getId(), categoryLimit.getCategory(), categoryLimit.getMonthlyLimit(), BigDecimal.ZERO);
    }

    @Transactional(readOnly = true)
    public List<MonthlyExpenseSummary> getSummaries(Long ownerId) {

        LocalDate now = LocalDate.now();

        LocalDate currentMonth = now.withDayOfMonth(1);
        LocalDate startDate = currentMonth.minusMonths(2);
        LocalDate endDate = currentMonth.plusMonths(1);

        return expenseRepository.findMonthlySummary(ownerId, startDate, endDate);
    }

    private CategoryLimit findOwnedLimit(Long ownerId, Long limitId) {
        CategoryLimit limit = categoryLimitRepository.findById(limitId)
                .orElseThrow(() -> new ResourceNotFoundException("Category Limit Not Found :" + limitId));
        if (!limit.getOwner().getId().equals(ownerId)) {
            throw new ResourceNotFoundException("Category Limit Not Found : " + limitId);
        }
        return limit;

    }
}
