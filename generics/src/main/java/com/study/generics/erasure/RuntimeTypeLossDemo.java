package com.study.generics.erasure;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 6.4：运行时类型信息丢失
 */
public class RuntimeTypeLossDemo {

    public static void main(String[] args) {
        List<String> strings = new ArrayList<>();
        List<Integer> integers = new ArrayList<>();

        System.out.println("List<String>.class == List<Integer>.class: "
                + (strings.getClass() == integers.getClass()));

        // 无法运行时判断 List 的元素类型
        inspect(strings);
        inspect(integers);

        // 获取元素类型需传入 Class<T> 或 TypeToken
        System.out.println("with Class<T>: " + GenericHolder.class.getName());
    }

    private static void inspect(List<?> list) {
        System.out.println("inspect runtime class: " + list.getClass().getSimpleName());
    }

    static class GenericHolder<T> {
        private T value;

        GenericHolder(T value) {
            this.value = value;
        }
    }
}
