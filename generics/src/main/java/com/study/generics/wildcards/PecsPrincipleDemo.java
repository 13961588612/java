package com.study.generics.wildcards;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 知识点 4.4：PECS — Producer Extends, Consumer Super
 * 专业 API 设计核心原则。
 */
public class PecsPrincipleDemo {

    public static void main(String[] args) {
        List<Integer> src = Arrays.asList(1, 2, 3);
        List<Number> dest = new ArrayList<>();

        copy(src, dest);
        System.out.println("copied: " + dest);

        List<Number> numbers = new ArrayList<>(Arrays.asList(1, 2, 3));
        double total = sum(numbers);
        System.out.println("sum = " + total);
    }

    /** src 是生产者 → ? extends T */
    public static <T> void copy(List<? extends T> src, List<? super T> dest) {
        for (T item : src) {
            dest.add(item);
        }
    }

    /** numbers 是生产者 → ? extends Number */
    public static double sum(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }
}
