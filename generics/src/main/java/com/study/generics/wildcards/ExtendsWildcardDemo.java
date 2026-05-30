package com.study.generics.wildcards;

import java.util.Arrays;
import java.util.List;

/**
 * 知识点 4.2：上界通配符 ? extends T — 生产者，只能安全读取
 */
public class ExtendsWildcardDemo {

    public static void main(String[] args) {
        List<Integer> ints = Arrays.asList(1, 2, 3);
        List<Double> doubles = Arrays.asList(1.1, 2.2);

        System.out.println("sum ints = " + sum(ints));
        System.out.println("sum doubles = " + sum(doubles));

        List<? extends Number> numbers = ints;
        Number first = numbers.get(0);
        System.out.println("first = " + first);
        // numbers.add(4); // 编译错误：不能写入
    }

    public static double sum(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }
}
