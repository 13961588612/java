package com.study.generics.pitfalls;

import com.study.generics.common.Box;

/**
 * 知识点 11.4：equals/hashCode 与泛型
 */
public class EqualsHashCodeDemo {

    public static void main(String[] args) {
        Box<String> a = new Box<>("same");
        Box<String> b = new Box<>("same");
        Box<Integer> c = new Box<>(100);

        System.out.println("a.equals(b): " + a.equals(b));
        System.out.println("a.hashCode() == b.hashCode(): " + (a.hashCode() == b.hashCode()));

        // 原始类型比较隐患
        Box raw = c;
        System.out.println("raw equals typed: " + raw.equals(a)); // false，类型不同
    }
}
