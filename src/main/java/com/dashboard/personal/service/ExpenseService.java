package com.dashboard.personal.service;

import com.dashboard.personal.dto.expense.ExpenseRequest;
import com.dashboard.personal.dto.expense.ExpenseResponse;
import com.dashboard.personal.entity.Expense;
import com.dashboard.personal.entity.User;
import com.dashboard.personal.exception.ResourceNotFoundException;
import com.dashboard.personal.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    @Transactional(readOnly = true)
    public List<ExpenseResponse> getExpenses(Long userId) {
        return expenseRepository.findByOwnerIdOrderByCreatedAtDesc(userId)
                .stream().map(ExpenseResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public ExpenseResponse getExpense(Long userId, Long taskId) {
        return ExpenseResponse.from(findOwnedExpense(userId, taskId));
    }

    @Transactional
    public ExpenseResponse createExpense(Long userId, User owner, ExpenseRequest request) {
        Expense expense = Expense.builder()
                .owner(owner)
                .title(request.getTitle())
                .quantity(request.getQuantity())
                .amount(request.getAmount())
                .note(request.getNote())
                .category(request.getCategory())
                .expenseDate(request.getExpenseDate())
                .build();
        return ExpenseResponse.from(expenseRepository.save(expense));
    }

    @Transactional
    public ExpenseResponse updateExpense(Long userId, Long expenseId, ExpenseRequest request) {
        Expense expense = findOwnedExpense(userId, expenseId);
        expense.setTitle(request.getTitle());
        expense.setQuantity(request.getQuantity());
        expense.setAmount(request.getAmount());
        expense.setNote(request.getNote());
        if (request.getCategory() != null) expense.setCategory(request.getCategory());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setUpdatedAt(Instant.now());
        return ExpenseResponse.from(expenseRepository.save(expense));
    }

    @Transactional
    public void deleteExpense(Long userId, Long expenseId) {
        Expense expense = findOwnedExpense(userId, expenseId);
        expenseRepository.delete(expense);
    }

    private Expense findOwnedExpense(Long userId, Long expenseId) {
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found: " + expenseId));
        if (!expense.getOwner().getId().equals(userId)) {
            throw new ResourceNotFoundException("Expense not found: " + expenseId);
        }
        return expense;
    }
}