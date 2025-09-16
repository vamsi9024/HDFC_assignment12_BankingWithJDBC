package org.example.domain.accounts;

import java.math.BigDecimal;

public class CurrentAccount extends Account{

    @Override
    public void deposit(BigDecimal amount) {
        balance = balance.add(amount);
    }

    @Override
    public void withdraw(BigDecimal amount) throws Exception {
        if (balance.compareTo(amount) < 0) {
            throw new Exception("Insufficient balance for Current Account");
        }
        balance = balance.subtract(amount);
    }
}
