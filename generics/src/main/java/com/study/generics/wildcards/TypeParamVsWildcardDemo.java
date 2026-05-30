package com.study.generics.wildcards;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 4.5：类型参数 <T> vs 通配符 <?> 选型
 */
public class TypeParamVsWildcardDemo {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("a");
        list.add("b");

        // 需要同一类型 T 在多处关联 → 用类型参数
        swap(list, 0, 1);
        System.out.println("after swap: " + list);

        // 只读/只写、无需关联 → 用通配符
        printAll(list);
        List<Number> numbers = new ArrayList<>();
        addOne(numbers);
        System.out.println("numbers = " + numbers);
    }

    /** 类型参数：输入输出是同一类型 T */
    public static <T> void swap(List<T> list, int i, int j) {
        T temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    /** 通配符：只读 */
    public static void printAll(List<?> list) {
        for (Object o : list) {
            System.out.println("  " + o);
        }
    }

    /** 通配符：只写 */
    public static void addOne(List<? super Integer> target) {
        target.add(1);
    }
}
