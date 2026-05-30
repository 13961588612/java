package com.study.generics.declaration;

import com.study.generics.common.Pair;

import java.util.HashMap;
import java.util.Map;

/**
 * 知识点 2.6：多类型参数 Map<K,V>、Pair<L,R>
 */
public class MultipleTypeParamsDemo {

    public static void main(String[] args) {
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 95);
        scores.put("Bob", 88);

        Pair<String, Integer> pair = Pair.of("Alice", 95);
        System.out.println("scores = " + scores);
        System.out.println("pair = " + pair);

        Triple<String, Integer, Boolean> triple = Triple.of("task", 1, true);
        System.out.println("triple = " + triple);
    }

    static final class Triple<A, B, C> {
        private final A first;
        private final B second;
        private final C third;

        private Triple(A first, B second, C third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }

        static <A, B, C> Triple<A, B, C> of(A first, B second, C third) {
            return new Triple<>(first, second, third);
        }

        @Override
        public String toString() {
            return "Triple{" + first + ", " + second + ", " + third + '}';
        }
    }
}
