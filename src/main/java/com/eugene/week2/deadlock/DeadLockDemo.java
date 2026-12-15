package com.eugene.week2.deadlock;

import java.math.BigDecimal;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class DeadLockDemo {
    public static void main(String[] args) {
        Account account1 = new Account(1, BigDecimal.valueOf(1000));
        Account account2 = new Account(2, BigDecimal.valueOf(2000));

        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Future<?> oneToTwo = executorService.submit(() -> Bank.transferWithLock(account1, account2, BigDecimal.valueOf(400L)));
        Future<?> twoToOne = executorService.submit(() -> Bank.transferWithLock(account2, account1, BigDecimal.valueOf(400L)));

        executorService.shutdown();
    }
}
