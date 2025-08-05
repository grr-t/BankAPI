package com.example.bank.enums;

import lombok.Getter;

@Getter
public enum OperationType {
    WITHDRAWAL(0),
    DEPOSIT(1),
    TRANSFER_OUT(2),
    TRANSFER_IN(3);

    private final int code;

    OperationType(int code) {
        this.code = code;
    }
}
