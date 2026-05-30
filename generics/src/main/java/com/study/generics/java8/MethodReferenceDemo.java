package com.study.generics.java8;

import java.util.Arrays;
import java.util.List;

/**
 * 知识点 12.1：方法引用与泛型推断
 */
public class MethodReferenceDemo {

    public static void main(String[] args) {
        List<String> words = Arrays.asList("java", "generics");

        words.forEach(System.out::println);
        int total = words.stream().mapToInt(String::length).sum();
        System.out.println("total length = " + total);
    }
}
