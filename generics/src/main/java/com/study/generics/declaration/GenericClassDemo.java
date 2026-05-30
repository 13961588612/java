package com.study.generics.declaration;

import com.study.generics.common.Box;

/**
 * 知识点 2.1：泛型类 class Box<T>
 */
public class GenericClassDemo {

    public static void main(String[] args) {
        Box<String> box = new Box<>("generics");
        System.out.println("Box<String>: " + box.getValue());

        Box<Integer> intBox = new Box<>(42);
        System.out.println("Box<Integer>: " + intBox.getValue());

        // 显式指定类型参数（通常由编译器推断）
        Box<Double> explicit = new Box<Double>(3.14);
        System.out.println("显式类型参数: " + explicit.getValue());
    }
}
