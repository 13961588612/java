package com.study.generics.pitfalls;

import java.util.Arrays;
import java.util.List;

/**
 * 知识点 11.1：@SuppressWarnings 最佳实践
 */
public class SuppressWarningsBestPracticeDemo {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("a", "b");
        String[] array = toArraySafe(list);
        System.out.println(Arrays.toString(array));
    }

    /** 最小范围抑制，并注释原因 */
    @SuppressWarnings("unchecked")
    private static <T> T[] toArraySafe(List<T> list) {
        return (T[]) list.toArray(); // 安全：list 元素类型已由 List<T> 保证
    }
}
