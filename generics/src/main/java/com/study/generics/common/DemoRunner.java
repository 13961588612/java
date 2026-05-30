package com.study.generics.common;

/**
 * 可选统一入口，列出各章节代表性 Demo 的包路径。
 */
public final class DemoRunner {

    private DemoRunner() {
    }

    public static void main(String[] args) {
        System.out.println("Java 1.8 泛型学习项目");
        System.out.println("请直接运行各章节 Demo 类的 main 方法。");
        System.out.println();
        System.out.println("推荐入门顺序：");
        System.out.println("  1. com.study.generics.basics.TypeSafetyDemo");
        System.out.println("  2. com.study.generics.wildcards.PecsPrincipleDemo");
        System.out.println("  3. com.study.generics.reflection.TypeTokenDemo");
        System.out.println("  4. com.study.generics.patterns.HeterogeneousContainerDemo");
    }
}
