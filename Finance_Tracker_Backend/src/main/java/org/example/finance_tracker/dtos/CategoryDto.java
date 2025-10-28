package org.example.finance_tracker.dtos;

import lombok.Data;
import org.example.finance_tracker.entities.TransactionType;

@Data
public class CategoryDto {
    private String id;
    private String name;
    private TransactionType type;
}
