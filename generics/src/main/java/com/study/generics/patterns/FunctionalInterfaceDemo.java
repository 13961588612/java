package com.study.generics.patterns;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * 知识点 10.5：函数式接口与泛型（Java 8）
 */
public class FunctionalInterfaceDemo {

    public static void main(String[] args) {
        Function<String, Integer> length = String::length;
        Predicate<String> nonEmpty = s -> !s.isEmpty();
        Supplier<String> supplier = () -> "generics";

        System.out.println("length: " + length.apply("hello"));
        System.out.println("nonEmpty: " + nonEmpty.test("hi"));
        System.out.println("supplier: " + supplier.get());
    }
}
