package org.payment.ledger;

import java.math.BigDecimal;
import java.time.Instant;

public class Transfer {

    private final BigDecimal amount;

    private final Instant date;

    private final int accountFrom;

    private final int accountTo;

    public BigDecimal getAmount() {
        return amount;
    }

    public Instant getDate() {
        return date;
    }

    public int getAccountFrom() {
        return accountFrom;
    }

    public int getAccountTo() {
        return accountTo;
    }

    public Transfer(BigDecimal amount, Instant date, int accountFrom, int accountTo) {
        this.amount = amount;
        this.date = date;
        this.accountFrom = accountFrom;
        this.accountTo = accountTo;
    }
}
