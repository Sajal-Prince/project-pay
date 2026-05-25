package com.projectpay.dto.dtos;

import com.projectpay.dto.enums.Status;

public class TransactionStatus {
    private Long userId;
    private String transactionId;
    private Double amount;
    private Status status;
}