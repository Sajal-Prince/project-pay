package org.projectpay.dtos;

import org.projectpay.enums.Status;

public class TransactionFraudStatus {
    private String transactionId;
    private Long userId;
    private Status transactionStatus;

    public TransactionFraudStatus() {
    }

    public TransactionFraudStatus(String transactionId, Long userId, Status transactionStatus) {
        this.transactionId = transactionId;
        this.userId = userId;
        this.transactionStatus = transactionStatus;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Status getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(Status transactionStatus) {
        this.transactionStatus = transactionStatus;
    }
}
