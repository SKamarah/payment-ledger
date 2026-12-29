package com.payment.ledger;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.payment.ledger.Account;
import org.payment.ledger.TransferService;

import static org.junit.jupiter.api.Assertions.*;

public class TransferTest {

    @Test
    void totalAfterTransferShouldBeTheSameAsBefore() {
        Account from = new Account(1, new BigDecimal("100.00"));
        Account to = new Account(2, new BigDecimal("50.00"));
        BigDecimal totalBefore = from.getBalance().add(to.getBalance());

        new TransferService().transfer(from, to, new BigDecimal("30.00"));

        assertEquals(totalBefore, from.getBalance().add(to.getBalance()));
    }

    @Test
    void accountBalancesShouldBeCorrectAfterTransfers() {
        Account from = new Account(1, new BigDecimal("100.00"));
        Account to = new Account(2, new BigDecimal("50.00"));

        new TransferService().transfer(from, to, new BigDecimal("30.00"));

        assertEquals(new BigDecimal("70.00"), from.getBalance());
        assertEquals(new BigDecimal("80.00"), to.getBalance());
    }

    @Test
    void shouldNotAllowOverdraft() {
        Account from = new Account(1, new BigDecimal("100.00"));
        Account to = new Account(2, new BigDecimal("50.00"));

        assertThrows(IllegalStateException.class,
                () -> new TransferService().transfer(from, to, new BigDecimal("130.00")));

        assertEquals(new BigDecimal("100.00"), from.getBalance());
        assertEquals(new BigDecimal("50.00"), to.getBalance());
    }

    @Test
    void accountBalanceShouldBeAllowedToEqualZero() {
        Account from = new Account(1, new BigDecimal("100.00"));
        Account to = new Account(2, new BigDecimal("500.00"));

        new TransferService().transfer(from, to, new BigDecimal("100.00"));

        assertEquals(new BigDecimal("0.00"), from.getBalance());
    }

    @Test
    void shouldNotAllowNegativeTransfers() {
        Account from = new Account(1, new BigDecimal("100.00"));
        Account to = new Account(2, new BigDecimal("500.00"));

        assertThrows(IllegalArgumentException.class,
                () -> new TransferService().transfer(from, to, new BigDecimal("-30.00")));

        assertEquals(new BigDecimal("100.00"), from.getBalance());
        assertEquals(new BigDecimal("500.00"), to.getBalance());
    }
}
