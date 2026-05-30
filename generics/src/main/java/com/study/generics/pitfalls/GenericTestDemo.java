package com.study.generics.pitfalls;

import java.util.Arrays;
import java.util.List;

/**
 * 知识点 11.7：单元测试泛型代码的思路
 * 完整测试见 src/test/java
 */
public class GenericTestDemo {

    public static void main(String[] args) {
        assertPecsBehavior();
        assertErasureBehavior();
        System.out.println("所有断言通过");
    }

    private static void assertPecsBehavior() {
        List<Integer> src = java.util.Arrays.asList(1, 2);
        List<Number> dest = new java.util.ArrayList<>();
        com.study.generics.wildcards.PecsPrincipleDemo.copy(src, dest);
        if (dest.size() != 2) {
            throw new AssertionError("PECS copy failed");
        }
    }

    private static void assertErasureBehavior() {
        List<String> a = new java.util.ArrayList<>();
        List<Integer> b = new java.util.ArrayList<>();
        if (a.getClass() != b.getClass()) {
            throw new AssertionError("Erasure behavior unexpected");
        }
    }
}
