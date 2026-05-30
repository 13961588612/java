package com.study.generics.basics;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 1.3：类型擦除（Type Erasure）概览
 * 编译后泛型信息被擦除，运行时只有原始类型。
 */
public class TypeErasureOverviewDemo {

    public static void main(String[] args) {
        List<String> strings = new ArrayList<>();
        List<Integer> integers = new ArrayList<>();

        // 运行时类型相同
        System.out.println("strings.getClass() == integers.getClass(): "
                + (strings.getClass() == integers.getClass()));
        System.out.println("运行时类型: " + strings.getClass().getName());

        // instanceof 只能检查原始类型
        System.out.println("strings instanceof List: " + (strings instanceof List));
        // System.out.println(strings instanceof List<String>); // 编译错误

        demonstrateErasure();
    }

    private static <T> void demonstrateErasure() {
        // 编译器插入 (T) 强转，擦除后方法签名变为 Object
        T value = cast("hello");
        System.out.println("擦除后 T 变为 Object 或其上界");
    }

    @SuppressWarnings("unchecked")
    private static <T> T cast(Object value) {
        return (T) value;
    }
    
}
