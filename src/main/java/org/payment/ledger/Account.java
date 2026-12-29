package org.payment.ledger;

import java.math.BigDecimal;

public class Account {

    private final int id;

    private BigDecimal balance;

    public int getId() {
        return id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public Account(int id, BigDecimal balance) {
        this.id = id;
        this.balance = balance;
    }

    public void deposit (BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        balance = balance.add(amount);
    }

    public void withdraw (BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        if (balance.compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient funds in account " + id);
        }

        balance = balance.subtract(amount);
    }




}
