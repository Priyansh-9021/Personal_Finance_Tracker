package org.example.finance_tracker.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.example.finance_tracker.entities.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class TransactionRequest {
    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be positive")
    private BigDecimal amount;

    @NotBlank(message = "Description cannot be blank")
    private String description;

    @NotNull(message = "Date cannot be null")
    private LocalDate date;

    @NotNull(message = "TransactionType cannot be null")
    private TransactionType type;

    @NotNull(message = "CategoryId cannot be null")
    private Long CategoryId;
}
