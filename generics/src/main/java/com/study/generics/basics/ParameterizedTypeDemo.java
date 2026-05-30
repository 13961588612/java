package com.study.generics.basics;

import com.study.generics.common.Box;
import com.study.generics.common.Pair;

import java.util.List;
import java.util.Map;

/**
 * 知识点 1.2：参数化类型（Parameterized Type）
 * 区分类型参数 T 与实际类型 String/Integer 等。
 */
public class ParameterizedTypeDemo {

    public static void main(String[] args) {
        Box<String> stringBox = new Box<>("text");
        Box<Integer> intBox = new Box<>(100);
        Pair<String, Integer> pair = Pair.of("age", 25);

        List<String> names = java.util.Arrays.asList("Alice", "Bob");
        Map<String, Integer> scores = java.util.Collections.singletonMap("math", 95);

        System.out.println("stringBox = " + stringBox);
        System.out.println("intBox = " + intBox);
        System.out.println("pair = " + pair);
        System.out.println("names = " + names);
        System.out.println("scores = " + scores);

        // 类型参数是占位符，实例化时替换为具体类型
        demonstrateTypeParameter();
    }

    private static <T> void demonstrateTypeParameter() {
        Box<T> placeholder = null; // 仅编译期概念，运行时不存在 T
        System.out.println("类型参数 T 在编译期由调用方推断或显式指定");
    }
    
}
