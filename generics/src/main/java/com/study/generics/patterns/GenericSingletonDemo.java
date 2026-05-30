package com.study.generics.patterns;

import java.util.Comparator;

/**
 * 知识点 10.2：泛型单例
 */
public class GenericSingletonDemo {

    private static final Comparator<String> NATURAL = Comparator.naturalOrder();
    private static final Comparator<String> BY_LENGTH =
            Comparator.comparingInt(String::length);

    public static void main(String[] args) {
        System.out.println("compare 'a' vs 'b': " + NATURAL.compare("a", "b"));
        System.out.println("compare 'hi' vs 'hey' by length: "
                + BY_LENGTH.compare("hi", "hey"));
    }
}
