package com.study.generics.bounded;

/**
 * 知识点 3.1：上界 T extends Number
 */
public class UpperBoundDemo {

    public static void main(String[] args) {
        System.out.println("sum(1, 2, 3) = " + sum(1, 2, 3));
        System.out.println("sum(1.5, 2.5) = " + sum(1.5, 2.5));
    }

    @SafeVarargs
    public static <T extends Number> double sum(T... numbers) {
        double total = 0;
        for (T n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }
}
