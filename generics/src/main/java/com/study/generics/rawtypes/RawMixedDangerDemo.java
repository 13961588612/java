package com.study.generics.rawtypes;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 7.2：混用 Raw 与 Parameterized 的隐患
 */
public class RawMixedDangerDemo {

    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void main(String[] args) {
        List<String> strings = new ArrayList<>();
        strings.add("safe");

        // Raw 赋值破坏类型安全
        List raw = strings;
        raw.add(42); // 编译期仅 unchecked 警告

        try {
            for (String s : strings) {
                System.out.println(s);
            }
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: " + e.getMessage());
        }

        System.out.println("最佳实践：禁止 raw type，启用 -Xlint:unchecked");
    }
}
