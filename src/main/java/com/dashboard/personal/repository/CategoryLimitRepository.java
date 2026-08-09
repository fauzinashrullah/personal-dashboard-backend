package com.dashboard.personal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dashboard.personal.entity.CategoryLimit;

public interface CategoryLimitRepository extends JpaRepository<CategoryLimit, Long> {

    List<CategoryLimit> findByOwnerId(Long ownerId);
    
    boolean existsByOwnerIdAndCategory(Long ownerId, CategoryLimit.Category category);
}
