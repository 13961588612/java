package com.study.generics.erasure;

/**
 * 知识点 6.1：擦除规则
 * 无界擦到 Object，有界擦到上界。
 */
public class ErasureRulesDemo {

    public static void main(String[] args) {
        System.out.println("无界 T → Object");
        printClass(new UnboundedHolder<String>().getClass());

        System.out.println("有界 T extends Number → Number");
        NumberHolder<Integer> holder = new NumberHolder<>(42);
        System.out.println("value = " + holder.getValue());

        demonstrateMethodErasure();
    }

    private static void printClass(Class<?> clazz) {
        System.out.println("  class: " + clazz.getSimpleName());
    }

    private static void demonstrateMethodErasure() {
        // 编译后：<T> T foo(T t) → Object foo(Object t)
        String s = foo("hello");
        Integer i = foo(100);
        System.out.println("foo String: " + s);
        System.out.println("foo Integer: " + i);
    }

    static <T> T foo(T value) {
        return value;
    }

    static class UnboundedHolder<T> {
    }

    static class NumberHolder<T extends Number> {
        private T value;

        NumberHolder(T value) {
            this.value = value;
        }

        T getValue() {
            return value;
        }

        double doubleValue() {
            return value.doubleValue(); // 擦除后可调用 Number 方法
        }
    }
}
