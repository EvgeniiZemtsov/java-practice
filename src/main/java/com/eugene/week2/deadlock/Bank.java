package com.eugene.week2.deadlock;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public class Bank {


    public static void transfer(Account from, Account to, BigDecimal amount) {
        synchronized (from) {
            System.out.println("Thread " + Thread.currentThread().getName() + " blocked the account " + from.getId());
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            synchronized (to) {
                System.out.println("Thread " + Thread.currentThread().getName() + " blocked the account " + to.getId());
                if (from.getBalance().compareTo(amount) >= 0) {
                    from.withdraw(amount);
                    to.deposit(amount);
                    System.out.println("Funds successfully transferred");
                }
            }
        }
    }

    public static void transferSafe(Account from, Account to, BigDecimal amount) {
        if (from.getId() == to.getId()) {
            return;
        }

        Account firstLock;
        Account secondLock;

        if (from.getId() > to.getId()) {
            firstLock = from;
            secondLock = to;
        } else {
            firstLock = to;
            secondLock = from;
        }

        synchronized (firstLock) {
            System.out.println("Thread " + Thread.currentThread().getName() + " blocked the account " + firstLock.getId());
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            synchronized (secondLock) {
                System.out.println("Thread " + Thread.currentThread().getName() + " blocked the account " + secondLock.getId());
                if (from.getBalance().compareTo(amount) >= 0) {
                    from.withdraw(amount);
                    to.deposit(amount);
                    System.out.println("Funds successfully transferred");
                }
            }
        }
    }

    public static void transferWithLock(Account from, Account to, BigDecimal amount) {
        if (from.getId() == to.getId()) {
            return;
        }

        int tries = 0;
        while (tries < 10) {
            try {
                tries++;
                if (from.getLock().tryLock(50, TimeUnit.MILLISECONDS)) {
                    try {
                        if (to.getLock().tryLock(50, TimeUnit.MILLISECONDS)) {
                            try {
                                if (from.getBalance().compareTo(amount) >= 0) {
                                    from.withdraw(amount);
                                    to.deposit(amount);
                                    System.out.println("Funds successfully transferred");
                                }
                                return;
                            }
                            finally {
                                to.getLock().unlock();
                            }
                        }
                    }
                    finally {
                        from.getLock().unlock();
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            try {
                Thread.sleep(ThreadLocalRandom.current().nextInt(10, 50));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
