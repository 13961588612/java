package com.study.generics.wildcards;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 4.6：通配符捕获（Wildcard Capture）
 * 编译器为 ? 生成辅助类型变量，使内部可操作。
 */
public class WildcardCaptureDemo {

    public static void main(String[] args) {
        List<?> list = new ArrayList<String>();
        // list.add("x"); // 编译错误

        // 通过捕获辅助方法写入
        addToWildcardList(list, "hello");
        System.out.println("list = " + list);

        reverse(list);
        System.out.println("reversed = " + list);
    }

    private static void addToWildcardList(List<?> list, String value) {
        helper(list, value);
    }

    private static <T> void helper(List<T> list, T value) {
        list.add(value);
    }

    /** 反转任意 List，利用捕获 */
    public static void reverse(List<?> list) {
        reverseHelper(list);
    }

    private static <T> void reverseHelper(List<T> list) {
        for (int i = 0, j = list.size() - 1; i < j; i++, j--) {
            T temp = list.get(i);
            list.set(i, list.get(j));
            list.set(j, temp);
        }
    }
}
