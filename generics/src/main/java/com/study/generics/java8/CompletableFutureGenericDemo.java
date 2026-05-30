package com.study.generics.java8;

import java.util.concurrent.CompletableFuture;

/**
 * 知识点 12.5：CompletableFuture<T> 异步泛型组合
 */
public class CompletableFutureGenericDemo {

    public static void main(String[] args) throws Exception {
        CompletableFuture<String> future = CompletableFuture
                .supplyAsync(() -> "hello")
                .thenApply(s -> s + " generics")
                .thenApply(String::toUpperCase);

        String result = future.get();
        System.out.println("result = " + result);

        CompletableFuture<Integer> length = future.thenApply(String::length);
        System.out.println("length = " + length.get());
    }
}
