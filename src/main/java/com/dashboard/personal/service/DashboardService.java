package com.dashboard.personal.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dashboard.personal.dto.dashboard.CategoryLimitResponse;
import com.dashboard.personal.dto.dashboard.LimitRequest;
import com.dashboard.personal.entity.CategoryLimit;
import com.dashboard.personal.entity.Expense.Category;
import com.dashboard.personal.exception.ResourceNotFoundException;
import com.dashboard.personal.repository.CategoryLimitRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final CategoryLimitRepository categoryLimitRepository;

    @Transactional(readOnly = true)
    public List<CategoryLimitResponse> getCategoryLimits(Long ownerId){
        return categoryLimitRepository.findByOwnerId(ownerId)
            .stream().map(CategoryLimitResponse::from).toList();
    }

    @Transactional
    public CategoryLimitResponse updateLimit(Long ownerId, Long limitId, BigDecimal request){
        CategoryLimit categoryLimit = findOwnedLimit(ownerId, limitId);
        categoryLimit.setMonthlyLimit(request);
        return CategoryLimitResponse.from(categoryLimit);
    }

    private CategoryLimit findOwnedLimit(Long ownerId, Long limitId){
        CategoryLimit limit = categoryLimitRepository.findById(limitId)
            .orElseThrow(() -> new ResourceNotFoundException("Category Limit Not Found :" + limitId) );
        if(!limit.getOwner().getId().equals(ownerId)){
            throw new ResourceNotFoundException("Category Limit Not Found : " + limitId);
        }
        return limit;

    }
}
