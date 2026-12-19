package com.projectpay.ledger_service.service;

import org.projectpay.dtos.TransactionPayloadDTO;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class TransactionDataProcessingService {
    @KafkaListener(topics = "payment-initiated-topic",groupId = "payment-initiated-ledger-group")
    public void transactionInitiated(TransactionPayloadDTO transactionPayloadDTO){


    }
}
