package com.study.generics.patterns;

import java.util.Optional;

/**
 * 知识点 10.7：Optional<T> 避免 null
 */
public class OptionalGenericDemo {

    public static void main(String[] args) {
        Optional<String> present = Optional.of("hello");
        Optional<String> empty = Optional.empty();

        System.out.println("orElse: " + empty.orElse("default"));
        present.ifPresent(v -> System.out.println("present: " + v));

        Optional<Integer> length = present.map(String::length);
        System.out.println("mapped length: " + length.orElse(0));
    }
}
