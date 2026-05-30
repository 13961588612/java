package com.study.generics.arrays;

import java.util.*;

/**
 * 知识点 8.4：集合框架泛型设计
 */
public class CollectionFrameworkDemo {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("a");
        Set<Integer> set = new HashSet<>(Arrays.asList(1, 2, 3));
        Map<String, Integer> map = new HashMap<>();
        map.put("score", 100);

        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.println("iterate: " + it.next());
        }

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        System.out.println("set = " + set);
    }
}
