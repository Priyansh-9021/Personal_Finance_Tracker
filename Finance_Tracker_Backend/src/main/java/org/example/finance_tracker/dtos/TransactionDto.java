package org.example.finance_tracker.dtos;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class TransactionDto {
    private String id;
    private String description;
    private BigDecimal amount;
    private LocalDate transactionDate;
    private String transactionType;
    private String category;
}
