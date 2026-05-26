package org.projectpay.dtos;
import org.projectpay.enums.Status;

public class TransactionStatus {
    private Long userId;
    private String transactionId;
    private Double amount;
    private Status status;
}