package org.example.finance_tracker.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.example.finance_tracker.entities.TransactionType;

@Data
public class CategoryRequest {
    @NotBlank(message = "Please enter the name of category")
    private String name;


    @NotNull(message = "Transaction type cannot be null")
    private TransactionType type;
}
