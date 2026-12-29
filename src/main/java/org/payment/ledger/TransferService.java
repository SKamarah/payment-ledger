package org.payment.ledger;

import java.math.BigDecimal;
import java.time.Instant;

public class TransferService {

    public Transfer transfer(Account from, Account to, BigDecimal amount) {
        from.withdraw(amount);
        to.deposit(amount);
        return new Transfer(amount, Instant.now(), from.getId(), to.getId());
    }
}
