package org.projectpay.dtos;
import org.projectpay.enums.Status;

public class TransactionStatus {
    private Long userId;
    private String transactionId;
    private Double amount;
    private Status status;

    public TransactionStatus(Long userId, String transactionId, Double amount, Status status) {
        this.userId = userId;
        this.transactionId = transactionId;
        this.amount = amount;
        this.status = status;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public TransactionStatus() {
    }
}