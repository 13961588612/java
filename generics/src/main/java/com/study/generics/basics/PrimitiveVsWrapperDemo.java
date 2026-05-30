package com.study.generics.basics;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 1.4：泛型与基本类型
 * Java 泛型不支持基本类型，必须使用包装类。
 */
public class PrimitiveVsWrapperDemo {

    public static void main(String[] args) {
        // List<int> list; // 编译错误

        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);

        // 自动装箱/拆箱
        int sum = 0;
        for (Integer n : numbers) {
            sum += n;
        }
        System.out.println("sum = " + sum);

        // 基本类型数组不受泛型限制
        int[] arr = {1, 2, 3};
        System.out.println("基本类型数组长度: " + arr.length);

        // 最佳实践：API 边界用包装类，内部计算可用基本类型
        double avg = numbers.stream().mapToInt(Integer::intValue).average().orElse(0);
        System.out.println("avg = " + avg);
    }
}
