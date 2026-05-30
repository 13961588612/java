package com.study.generics.erasure;

import java.util.List;

/**
 * 知识点 6.3：重载与擦除冲突
 * 同一擦除签名不能重载。
 */
public class OverloadErasureConflictDemo {

    public static void main(String[] args) {
        print("string");
        print(42);
        print(java.util.Arrays.asList("a", "b"));
    }

    public static void print(String s) {
        System.out.println("String: " + s);
    }

    public static void print(Integer i) {
        System.out.println("Integer: " + i);
    }

    public static void print(List<String> list) {
        System.out.println("List<String>: " + list);
    }

    // 编译错误：擦除后与 print(List<String>) 签名相同
    // public static void print(List<Integer> list) { }

    // 替代方案：不同方法名
    public static void printIntList(List<Integer> list) {
        System.out.println("List<Integer>: " + list);
    }
}
