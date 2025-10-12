package com.example.expenseTracker.dto;

import com.example.expenseTracker.model.Users;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseDTO {
    private Long expenseId;
    private Long usersId;

    private BigDecimal amount;
    private String category;
    private String description;
    private LocalDate date;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
