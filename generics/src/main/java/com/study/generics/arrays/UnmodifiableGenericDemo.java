package com.study.generics.arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 知识点 8.5：不可变泛型集合
 */
public class UnmodifiableGenericDemo {

    public static void main(String[] args) {
        List<String> mutable = new ArrayList<>();
        mutable.add("a");
        mutable.add("b");

        List<String> immutable = Collections.unmodifiableList(mutable);
        System.out.println("immutable = " + immutable);

        // immutable.add("c"); // UnsupportedOperationException

        // 专业写法：通配符只读视图
        printAll(immutable);
    }

    private static void printAll(List<? extends String> list) {
        for (String s : list) {
            System.out.println("  " + s);
        }
    }
}
