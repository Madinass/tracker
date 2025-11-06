package com.example.expensetracker.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ExpenseDTO {
    private String description;
    private BigDecimal amount;
    private LocalDate date;
    private String category;
}