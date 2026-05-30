package com.study.generics.inheritance;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 知识点 5.4：协变/逆变在 Java 中的表达
 */
public class CovarianceDemo {

    public static void main(String[] args) {
        List<Integer> integers = Arrays.asList(1, 2, 3);

        // 协变：? extends Number 可读
        List<? extends Number> covariant = integers;
        Number n = covariant.get(0);
        System.out.println("covariant read: " + n);

        // 逆变：? super Integer 可写
        List<Number> numbers = new ArrayList<>();
        List<? super Integer> contravariant = numbers;
        contravariant.add(42);
        System.out.println("contravariant write: " + numbers);

        // 不变：List<Integer> 不能赋给 List<Number>
        // List<Number> bad = integers; // 编译错误
    }
}
