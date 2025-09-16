package org.example.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transcation {
    private String txnId;
    private String accountNo;
    private String txnType;
    private BigDecimal amount;
    private LocalDateTime timestamp;

    public Transcation(String txnId, String accountNo, String txnType, BigDecimal amount, LocalDateTime timestamp) {
        this.txnId = txnId;
        this.accountNo = accountNo;
        this.txnType = txnType;
        this.amount = amount;
        this.timestamp = timestamp;
    }

    public String getTxnId() {
        return txnId;
    }

    public void setTxnId(String txnId) {
        this.txnId = txnId;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getTxnType() {
        return txnType;
    }

    public void setTxnType(String txnType) {
        this.txnType = txnType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
