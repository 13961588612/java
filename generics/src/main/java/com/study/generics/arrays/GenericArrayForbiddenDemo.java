package com.study.generics.arrays;

/**
 * 知识点 8.1：不能创建泛型数组 new T[n]
 */
public class GenericArrayForbiddenDemo {

    public static void main(String[] args) {
        // T[] array = new T[10]; // 编译错误

        // 原因：擦除后数组无法保证元素类型安全
        demonstrateWhyForbidden();
    }

    @SuppressWarnings("unchecked")
    private static <T> void demonstrateWhyForbidden() {
        // 若允许，以下代码可编译但运行时出错
        Object[] objects = new Object[2];
        objects[0] = "string";
        objects[1] = 42;
        System.out.println("Object[] 可存储任意类型，但泛型需保证 homogeneity");
    }
}
