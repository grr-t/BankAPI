package com.example.bank.service;

import com.example.bank.model.Operation;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface AccountService {
    BigDecimal getBalance(Long userId);
    void putMoney(Long userId, BigDecimal amount);
    void takeMoney(Long userId, BigDecimal amount);
    List<Operation> getOperationList(Long userId, LocalDateTime startDate, LocalDateTime endDate);
}