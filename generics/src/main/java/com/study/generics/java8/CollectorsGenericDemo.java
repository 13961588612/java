package com.study.generics.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 知识点 12.4：Collectors 泛型工具
 */
public class CollectorsGenericDemo {

    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "apricot", "blueberry");

        Map<Character, List<String>> grouped = words.stream()
                .collect(Collectors.groupingBy(s -> s.charAt(0)));
        System.out.println("grouped = " + grouped);

        Map<String, Integer> lengths = words.stream()
                .collect(Collectors.toMap(s -> s, String::length));
        System.out.println("lengths = " + lengths);
    }
}
