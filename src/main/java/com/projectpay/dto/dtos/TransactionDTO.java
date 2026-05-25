package com.projectpay.dto.dtos;

public class TransactionDTO {
    private String transactionId;

    public TransactionDTO() {}

    public TransactionDTO(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
}