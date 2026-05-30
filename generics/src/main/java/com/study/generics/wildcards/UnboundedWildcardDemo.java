package com.study.generics.wildcards;

import java.util.Arrays;
import java.util.List;

/**
 * 知识点 4.1：无界通配符 ?
 * 适用于只关心元素结构、不关心具体类型的只读场景。
 */
public class UnboundedWildcardDemo {

    public static void main(String[] args) {
        List<String> strings = Arrays.asList("a", "b");
        List<Integer> integers = Arrays.asList(1, 2);

        printSize(strings);
        printSize(integers);

        // List<?> 不能 add（除 null）
        List<?> unknown = strings;
        System.out.println("first element: " + unknown.get(0));
        // unknown.add("x"); // 编译错误
    }

    private static void printSize(List<?> list) {
        System.out.println("size = " + list.size() + ", list = " + list);
    }
}
