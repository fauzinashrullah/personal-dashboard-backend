package com.dashboard.personal.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "category_limit", uniqueConstraints = {
    @UniqueConstraint(
        name = "uk_category_limit_owner_category",
        columnNames = {"owner_id", "category"}
    )
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryLimit {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 200)
    private Category category;

    @Column(nullable = false, length = 200, name = "monthly_limit")
    private BigDecimal monthlyLimit;

    public enum Category { KEBUTUHAN, MAKAN, JAJAN, HIGH_VALUE, WEARABLE, HOUSEHOLD, OPERASIONAL, MAINTENANCE, MODIFIKASI }

}
