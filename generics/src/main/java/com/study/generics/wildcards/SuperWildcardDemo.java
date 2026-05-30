package com.study.generics.wildcards;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 4.3：下界通配符 ? super T — 消费者，只能安全写入
 */
public class SuperWildcardDemo {

    public static void main(String[] args) {
        List<Number> numbers = new ArrayList<>();
        List<Integer> integers = new ArrayList<>();

        addIntegers(numbers);
        addIntegers(integers);

        System.out.println("numbers = " + numbers);
        System.out.println("integers = " + integers);

        List<? super Integer> sink = numbers;
        Integer value = (Integer) sink.get(0); // 读取需强转，类型不确定
        System.out.println("read with cast: " + value);
    }

    public static void addIntegers(List<? super Integer> target) {
        target.add(1);
        target.add(2);
    }
}
