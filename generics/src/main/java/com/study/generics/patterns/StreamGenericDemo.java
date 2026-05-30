package com.study.generics.patterns;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 知识点 10.6：Stream API 中的泛型
 */
public class StreamGenericDemo {

    public static void main(String[] args) {
        List<String> words = Arrays.asList("java", "generics", "stream");

        List<String> upper = words.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        int totalLength = words.stream()
                .mapToInt(String::length)
                .sum();

        System.out.println("upper = " + upper);
        System.out.println("totalLength = " + totalLength);
    }
}
