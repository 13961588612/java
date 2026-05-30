package com.study.generics.erasure;

import java.util.Arrays;
import java.util.List;

/**
 * 知识点 6.5：@SuppressWarnings("unchecked") 使用规范
 * 仅在证明安全时使用，并注释原因。
 */
public class SuppressWarningsDemo {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("a", "b", "c");
        String[] array = toArray(list, String.class);
        System.out.println("array = " + Arrays.toString(array));
    }

    /**
     * 安全：clazz 与 list 元素类型由调用方保证一致。
     */
    @SuppressWarnings("unchecked")
    public static <T> T[] toArray(List<T> list, Class<T> clazz) {
        T[] array = (T[]) java.lang.reflect.Array.newInstance(clazz, list.size());
        return list.toArray(array);
    }
}
