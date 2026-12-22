package com.banking.transactionservice.entity;

/**
 * Transaction Lifecycle flow:
 * 
 * PENDING -> PROCESSING -> COMPLETED (clean transaction)
 * PENDING -> PROCESSING -> PENDING_VERIFIATION (fraud suspicions)
 * PENDING -> PROCESSING -> PENDING_VERIFICATION -> COMPLETED (verified)
 * PENDING -> PROCESSING -> PENDING_VERIFICATION -> FLAGGED (SAGA refund)
 * PENDING -> PROCESSING -> FAILED
 * PENDING -> PROCESSING -> FLAGGED
 */
public enum TransactionStatus {

    PENDING,
    PROCESSING,
    PENDING_VERIFICATION,
    COMPLETED,
    FAILED,
    FLAGGED

}
