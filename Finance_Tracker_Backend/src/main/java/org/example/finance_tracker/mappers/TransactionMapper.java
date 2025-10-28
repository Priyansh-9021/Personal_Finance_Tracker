package org.example.finance_tracker.mappers;

import org.example.finance_tracker.dtos.TransactionDto;
import org.example.finance_tracker.dtos.TransactionRequest;
import org.example.finance_tracker.entities.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    @Mapping(source = "category.name", target = "category")
    TransactionDto toDto(Transaction transaction);
    Transaction toEntity(TransactionRequest request);
}
