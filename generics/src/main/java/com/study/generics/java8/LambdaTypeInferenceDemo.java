package com.study.generics.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

/**
 * 知识点 12.2：Lambda 类型推断
 */
public class LambdaTypeInferenceDemo {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("a", "bb", "ccc");

        // 编译器推断 T = String, R = Integer
        Function<String, Integer> fn = String::length;
        list.stream().map(fn).forEach(n -> System.out.println("length: " + n));

        // 显式类型参数（罕见）
        List<Integer> lengths = map(list, s -> s.length());
        System.out.println("lengths = " + lengths);
    }

    private static <T, R> List<R> map(List<T> list, Function<T, R> mapper) {
        return list.stream().map(mapper).collect(java.util.stream.Collectors.toList());
    }
}
