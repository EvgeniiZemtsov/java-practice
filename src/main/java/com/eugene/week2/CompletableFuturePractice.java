package com.eugene.week2;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CompletableFuturePractice {

    public static void main(String[] args) {
        System.out.println(testParallelExecution());
        System.out.println(testSequentialExecution());
    }

    private static long testSequentialExecution() {
        ExecutorService executor = Executors.newFixedThreadPool(4);
        long duration;
        try {
            long start = System.nanoTime();
            CompletableFuture<String> stringCompletableFuture = CompletableFuture.supplyAsync(CompletableFuturePractice::getString, executor);

            CompletableFuture<Integer> resultCompletableFuture = stringCompletableFuture
                    .thenCompose(string -> CompletableFuture.supplyAsync(CompletableFuturePractice::getInt, executor));
            CompletableFuture<Integer> finalCompletableFuture = resultCompletableFuture
                    .orTimeout(5, TimeUnit.SECONDS)
                    .exceptionally(e -> -1);
            finalCompletableFuture.join();
            long end = System.nanoTime();
            duration = end - start;
        } finally {
            executor.shutdown();
        }
        return duration;
    }

    private static long testParallelExecution() {
        ExecutorService executor = Executors.newFixedThreadPool(4);
        long duration;
        try {
            long start = System.nanoTime();
            CompletableFuture<String> stringCompletableFuture = CompletableFuture.supplyAsync(CompletableFuturePractice::getString, executor);
            CompletableFuture<Integer> integerCompletableFuture = CompletableFuture.supplyAsync(CompletableFuturePractice::getInt, executor);

            CompletableFuture<String> resultCompletableFuture = stringCompletableFuture
                    .thenCombine(integerCompletableFuture, (str, num) -> str + num);
            CompletableFuture<String> finalCompletableFuture = resultCompletableFuture
                    .orTimeout(5, TimeUnit.SECONDS)
                    .exceptionally(e -> "fail");
            finalCompletableFuture.join();
            long end = System.nanoTime();
            duration = end - start;
        } finally {
            executor.shutdown();
        }
        return duration;
    }

    private static String getString() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return "Return String after 1 seconds delay";
    }

    private static int getInt() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return 5;
    }
}
