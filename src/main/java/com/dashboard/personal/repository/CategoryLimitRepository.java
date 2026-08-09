package com.dashboard.personal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dashboard.personal.entity.CategoryLimit;
import com.dashboard.personal.entity.Expense;

public interface CategoryLimitRepository extends JpaRepository<CategoryLimit, Long> {

    List<CategoryLimit> findByOwnerId(Long ownerId);
    
    boolean existsByOwnerIdAndCategory(Long ownerId, Expense.Category category);
}
