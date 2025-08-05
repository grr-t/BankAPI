package com.example.bank.controller;

import com.example.bank.model.Operation;
import com.example.bank.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/account")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @GetMapping("/balance")
    public ResponseEntity<?> getBalance(@RequestParam Long userId) {
        try {
            BigDecimal balance = accountService.getBalance(userId);
            return ResponseEntity.ok()
                    .body(Map.of("status", 1, "balance", balance));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("status", -1, "message", e.getMessage()));
        }
    }

    @GetMapping("/operations")
    public ResponseEntity<?> getOperationList(
            @RequestParam Long userId,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime startDate,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime endDate) {

        try {
            List<Operation> operations = accountService.getOperationList(userId, startDate, endDate);

            List<OperationResponse> result = operations.stream()
                    .map(this::convertToResponse)
                    .collect(Collectors.toList());

            return ResponseEntity.ok().body(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    private OperationResponse convertToResponse(Operation operation) {
        return new OperationResponse(
                operation.getOperationDate(),
                getOperationTypeName(operation.getType()),
                operation.getAmount()
        );
    }

    private String getOperationTypeName(int typeCode) {
        return switch (typeCode) {
            case 0 -> "снятие со счета";
            case 1 -> "пополнение счета";
            case 2 -> "перевод другому клиенту";
            case 3 -> "перевод от другого клиента";
            default -> "неизвестная операция";
        };
    }

    public record OperationResponse(
            LocalDateTime date,
            String operationType,
            BigDecimal amount
    ) {}

    @PutMapping("/put")
    public ResponseEntity<?> putMoney (@RequestParam Long userId, @RequestParam BigDecimal amount) {
        try {
            accountService.putMoney(userId, amount);
            return ResponseEntity.ok()
                    .body(Map.of("status", 1));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("status", 0, "message", e.getMessage()));
        }
    }

    @PostMapping("/take")
    public ResponseEntity<?> takeMoney (@RequestParam Long userId, @RequestParam BigDecimal amount) {
        try {
            accountService.takeMoney(userId, amount);
            return ResponseEntity.ok()
                    .body(Map.of("status", 1));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("status", 0, "message", e.getMessage()));
        }
    }

}
