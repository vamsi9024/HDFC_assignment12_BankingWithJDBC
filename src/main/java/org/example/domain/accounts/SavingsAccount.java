package org.example.domain.accounts;

import java.math.BigDecimal;

public class SavingsAccount extends Account{

    private static final BigDecimal MIN_BALANCE = new BigDecimal("500.00");

    @Override
    public void deposit(BigDecimal amount) {
        balance = balance.add(amount);
    }

    @Override
    public void withdraw(BigDecimal amount) throws Exception {
        if (balance.subtract(amount).compareTo(MIN_BALANCE) < 0) {
            throw new Exception("Insufficient balance for Savings Account");
        }
        balance = balance.subtract(amount);
    }
}
