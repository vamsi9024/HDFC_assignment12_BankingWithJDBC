package org.example.domain.accounts;

import java.math.BigDecimal;

public abstract class Account {
    protected String accountNo;
    protected String customerId;
    protected BigDecimal balance;

    public abstract void deposit(BigDecimal amount);
    public abstract void withdraw(BigDecimal amount) throws Exception;

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
