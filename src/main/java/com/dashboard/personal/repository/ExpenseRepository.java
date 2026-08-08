package com.dashboard.personal.repository;

import com.dashboard.personal.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByOwnerIdOrderByCreatedAtDesc(Long ownerId);
}