package com.study.generics.arrays;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 8.3：List<T>[] 禁止 — 堆污染（Heap Pollution）
 */
public class ListArrayHeapPollutionDemo {

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        // 数组协变 + 擦除 = 灾难
        List<String>[] arrayOfLists = new List[2];
        arrayOfLists[0] = new ArrayList<>();
        arrayOfLists[1] = new ArrayList<>();

        List<Integer> intList = new ArrayList<>();
        intList.add(42);

        // 通过 Object[] 绕过编译检查
        Object[] objArray = arrayOfLists;
        objArray[0] = intList; // 堆污染：String[] 槽位放入 List<Integer>

        try {
            String s = arrayOfLists[0].get(0);
            System.out.println(s);
        } catch (ClassCastException e) {
            System.out.println("Heap Pollution → ClassCastException: " + e.getMessage());
        }

        System.out.println("最佳实践：用 List<List<T>> 替代 List<T>[]");
    }
}
