package com.study.generics.basics;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 1.1：泛型出现背景 — 类型安全 vs Object + 强转
 * 最佳实践：使用参数化类型，让编译器在编译期捕获类型错误。
 */
public class TypeSafetyDemo {

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        badPractice();
        goodPractice();
    }

    /** 反例：运行时 ClassCastException */
    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void badPractice() {
        List list = new ArrayList();
        list.add("hello");
        list.add(42); // 编译期无警告（raw type 混用）

        try {
            String s = (String) list.get(1);
            System.out.println(s);
        } catch (ClassCastException e) {
            System.out.println("badPractice: ClassCastException - " + e.getMessage());
        }
    }

    /** 最佳实践：编译期类型检查 */
    private static void goodPractice() {
        List<String> list = new ArrayList<>();
        list.add("hello");
        // list.add(42); // 编译错误，无法在编译期混入 Integer

        String s = list.get(0);
        System.out.println("goodPractice: " + s);
    }
}
