package com.dashboard.personal.config;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Component;

import com.dashboard.personal.entity.CategoryLimit;
import com.dashboard.personal.entity.Expense;
import com.dashboard.personal.entity.User;
import com.dashboard.personal.repository.CategoryLimitRepository;
import com.dashboard.personal.repository.UserRepository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CategoryLimitInitializer {
    
    private final UserRepository userRepository;
    private final CategoryLimitRepository limitRepository;

    @PostConstruct
    public void initializer(){
        List<User> users = userRepository.findAll();

        for(User user : users){
            for(Expense.Category category : Expense.Category.values()){

                if(!limitRepository.existsByOwnerIdAndCategory(user.getId(), category)){
                    CategoryLimit limit = CategoryLimit.builder()
                        .owner(user)
                        .category(category)
                        .monthlyLimit(BigDecimal.ZERO)
                        .build();
                    limitRepository.save(limit);
                }
            }
        }
    }
}
