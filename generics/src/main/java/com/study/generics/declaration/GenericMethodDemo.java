package com.study.generics.declaration;

import java.util.Arrays;
import java.util.List;

/**
 * 知识点 2.3：泛型方法 — 方法级类型参数，独立于类泛型
 */
public class GenericMethodDemo {

    public static void main(String[] args) {
        String[] arr = {"a", "b", "c"};
        List<String> list = GenericMethodDemo.<String>asList(arr);
        System.out.println("asList: " + list);

        // 类型推断
        List<Integer> nums = asList(1, 2, 3);
        System.out.println("inferred: " + nums);

        swap(arr, 0, 2);
        System.out.println("after swap: " + Arrays.toString(arr));
    }

    @SafeVarargs
    public static <T> List<T> asList(T... elements) {
        return Arrays.asList(elements);
    }

    public static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
