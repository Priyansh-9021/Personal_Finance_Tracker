package org.example.finance_tracker.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.finance_tracker.auth.AuthService;
import org.example.finance_tracker.dtos.TransactionDto;
import org.example.finance_tracker.dtos.TransactionRequest;
import org.example.finance_tracker.entities.Transaction;
import org.example.finance_tracker.mappers.TransactionMapper;
import org.example.finance_tracker.repositories.CategoryRepository;
import org.example.finance_tracker.repositories.TransactionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/transactions")
@AllArgsConstructor
public class TransactionController
{
    private final AuthService authService;
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final CategoryRepository categoryRepository;

    @GetMapping
    public ResponseEntity<List<TransactionDto>> listTransactions(
    ){
        var currUser = authService.getCurrentUser();
        return ResponseEntity.ok().body(
                transactionRepository.findByUserId(currUser.getId())
                        .stream()
                        .map(transactionMapper::toDto)
                        .toList()
        );
    }

    @PostMapping
    public ResponseEntity<?> saveTransaction(
            @Valid @RequestBody TransactionRequest request,
            UriComponentsBuilder builder
    ) {
        var currUser = authService.getCurrentUser();
        var category = categoryRepository.findByIdAndUserId(request.getCategoryId(), currUser.getId())
                .orElse(null);

        if (category == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                    Map.of("error", "Invalid categoryId: Category not found or you do not have permission to use it.")
            );
        }

        //Manually creating the Transaction entity
        var transaction = new Transaction();
        transaction.setUser(currUser);
        transaction.setCategory(category);
        transaction.setAmount(request.getAmount());
        transaction.setDescription(request.getDescription());
        transaction.setType(request.getType());
        transaction.setDate(request.getDate());

        transactionRepository.save(transaction);

        var transactionDto = transactionMapper.toDto(transaction);
        var uri = builder.path("/transactions/{id}").buildAndExpand(transaction.getId()).toUri();

        return ResponseEntity.created(uri).body(transactionDto);
    }
}
