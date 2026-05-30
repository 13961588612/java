package com.study.generics.pitfalls;

import java.util.List;

/**
 * 知识点 11.3：避免 Object 强转链
 */
public class AvoidCastChainDemo {

    public static void main(String[] args) {
        Object raw = "hello";
        badChain(raw);

        List<String> list = java.util.Collections.singletonList("hello");
        goodWay(list);
    }

    /** 反例：多层强转 */
    @SuppressWarnings("unchecked")
    private static void badChain(Object obj) {
        String s = (String) ((Object) obj);
        System.out.println("badChain: " + s);
    }

    /** 最佳实践：泛型保证类型 */
    private static void goodWay(List<String> list) {
        String s = list.get(0);
        System.out.println("goodWay: " + s);
    }
}
