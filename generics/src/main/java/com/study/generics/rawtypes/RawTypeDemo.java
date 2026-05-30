package com.study.generics.rawtypes;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 7.1：Raw Type vs Parameterized Type
 */
public class RawTypeDemo {

    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void main(String[] args) {
        // Raw type — 遗留写法，产生 unchecked 警告
        List rawList = new ArrayList();
        rawList.add("hello");
        rawList.add(123);

        // Parameterized type — 最佳实践
        List<String> typedList = new ArrayList<>();
        typedList.add("hello");

        System.out.println("rawList = " + rawList);
        System.out.println("typedList = " + typedList);
    }
}
