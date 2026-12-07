package com.eugene.week1;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;

public class Main {
    static int counter = 0;

    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            testAtomic();
            testSyncronized();
            testLongAdder();
        }
        System.out.println(testAtomic());
        System.out.println(testSyncronized());
        System.out.println(testLongAdder());
    }

    private static long testAtomic() {
        AtomicInteger count = new AtomicInteger(0);
        ExecutorService executor = Executors.newFixedThreadPool(10);
        long start = System.nanoTime();
        for (int i = 0; i < 10; i++) {
            executor.submit(() -> {
                for (int j = 0; j < 100_000; j++) {
                    count.incrementAndGet();
                }
            });
        }

        executor.shutdown();
        try {
            executor.awaitTermination(1, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        long end = System.nanoTime();
        return end - start;
    }

    private static long testSyncronized() {
        counter = 0;
        Object counterMonitor = new Object();
        ExecutorService executor = Executors.newFixedThreadPool(10);
        long start = System.nanoTime();
        for (int i = 0; i < 10; i++) {
            executor.submit(() -> {
                for (int j = 0; j < 100_000; j++) {
                    synchronized (counterMonitor) {
                        counter++;
                    }
                }
            });
        }

        executor.shutdown();
        try {
            executor.awaitTermination(1, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        long end = System.nanoTime();
        return end - start;
    }

    private static long testLongAdder() {
        LongAdder count = new LongAdder();
        ExecutorService executor = Executors.newFixedThreadPool(10);
        List<Future<?>> futures = new ArrayList<>();
        long start = System.nanoTime();
        for (int i = 0; i < 10; i++) {
            Future<?> future = executor.submit(() -> {
                for (int j = 0; j < 100_000; j++) {
                    count.increment();
                }
            });
            futures.add(future);
        }

        for (Future<?> future : futures) {
            try {
                future.get();
            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
        }
        long sum = count.sum();
        long end = System.nanoTime();
        executor.shutdown();
        return end - start;
    }
}

