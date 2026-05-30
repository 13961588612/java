package com.study.generics.bounded;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 3.3：类型参数声明中不能使用 super，仅通配符可用
 */
public class LowerBoundLimitDemo {

    public static void main(String[] args) {
        List<Integer> integers = new ArrayList<>();
        integers.add(1);
        integers.add(2);

        // 通配符下界：消费者场景
        addNumbers(integers);
        System.out.println("integers = " + integers);

        List<Number> numbers = new ArrayList<>();
        addNumbers(numbers);
        numbers.add(3.14);
        System.out.println("numbers = " + numbers);

        // 错误示例（注释）：
        // class Bad<T super Number> { }
        // <T super Integer> void method(T t) { }
    }

    /** 使用 ? super Integer 而非 T super Integer */
    private static void addNumbers(List<? super Integer> target) {
        target.add(100);
        target.add(200);
    }
}
