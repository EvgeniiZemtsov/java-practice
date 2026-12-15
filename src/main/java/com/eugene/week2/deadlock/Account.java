package com.eugene.week2.deadlock;

import java.math.BigDecimal;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Account {
    private final Lock lock = new ReentrantLock();
    private final int id;
    private BigDecimal balance;

    public Account(int id, BigDecimal initialBalance) {
        this.id = id;
        this.balance = initialBalance;
    }

    public void withdraw(BigDecimal amount) {
        balance = balance.subtract(amount);
    }

    public void deposit(BigDecimal amount) {
        balance = balance.add(amount);
    }

    public int getId() {
        return id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public Lock getLock() {
        return lock;
    }
}
