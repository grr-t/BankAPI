package com.example.bank.service;

import com.example.bank.enums.OperationType;
import com.example.bank.model.Operation;
import com.example.bank.model.User;
import com.example.bank.repository.OperationRepository;
import com.example.bank.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {
    private final UserRepository userRepository;
    private final OperationRepository operationRepository;

    public AccountServiceImpl(UserRepository userRepository,
                              OperationRepository operationRepository) {
        this.userRepository = userRepository;
        this.operationRepository = operationRepository;
    }

    @Override
    public BigDecimal getBalance(Long userId) {
        return userRepository.findBalanceByUserId(userId);
    }

    @Override
    @Transactional
    public void putMoney(Long userId, BigDecimal amount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setCurrentBalance(user.getCurrentBalance().add(amount));
        userRepository.save(user);

        addOperation(userId, OperationType.DEPOSIT, amount);
    }

    @Override
    @Transactional
    public void takeMoney(Long userId, BigDecimal amount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getCurrentBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        user.setCurrentBalance(user.getCurrentBalance().subtract(amount));
        userRepository.save(user);

        addOperation(userId, OperationType.WITHDRAWAL, amount);
    }

    @Override
    public List<Operation> getOperationList(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        return operationRepository.findByUserIdAndDateRange(userId, startDate, endDate);
    }

    private void addOperation(Long userId, OperationType type, BigDecimal amount) {
        Operation operation = new Operation();
        operation.setUserId(userId);
        operation.setType(type.getCode());
        operation.setAmount(amount);
        operation.setOperationDate(LocalDateTime.now());
        operationRepository.save(operation);
    }
}
