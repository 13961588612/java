package com.study.generics.bounded;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 知识点 3.5：T extends Comparable<T> 专业排序写法
 */
public class ComparableBoundDemo {

    public static void main(String[] args) {
        List<String> words = Arrays.asList("banana", "apple", "cherry");
        sort(words);
        System.out.println("sorted: " + words);

        List<Integer> nums = Arrays.asList(3, 1, 2);
        sort(nums);
        System.out.println("sorted nums: " + nums);
    }

    public static <T extends Comparable<T>> void sort(List<T> list) {
        Collections.sort(list);
    }

    public static <T extends Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }
}
