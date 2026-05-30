package com.study.generics.pitfalls;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 11.2：对外 API 优先通配符
 */
public class ApiWildcardBestPracticeDemo {

    public static void main(String[] args) {
        List<Integer> src = java.util.Arrays.asList(1, 2, 3);
        List<Number> dest = new ArrayList<>();

        CollectionUtils.copy(src, dest);
        System.out.println("dest = " + dest);
    }

    /** 专业 API：src 生产者 extends，dest 消费者 super */
    static final class CollectionUtils {
        private CollectionUtils() {
        }

        public static <T> void copy(List<? extends T> src, List<? super T> dest) {
            for (T item : src) {
                dest.add(item);
            }
        }

        public static double sumNumbers(List<? extends Number> numbers) {
            double total = 0;
            for (Number n : numbers) {
                total += n.doubleValue();
            }
            return total;
        }
    }
}
