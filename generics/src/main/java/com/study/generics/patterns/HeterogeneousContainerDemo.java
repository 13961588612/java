package com.study.generics.patterns;

import java.util.HashMap;
import java.util.Map;

/**
 * 知识点 10.4：类型安全的异构容器（Effective Java Item 29）
 */
public class HeterogeneousContainerDemo {

    public static void main(String[] args) {
        Favorites favorites = new Favorites();
        favorites.put(String.class, "hello");
        favorites.put(Integer.class, 42);

        String s = favorites.get(String.class);
        Integer i = favorites.get(Integer.class);

        System.out.println("String: " + s);
        System.out.println("Integer: " + i);
    }

    static class Favorites {
        private final Map<Class<?>, Object> favorites = new HashMap<>();

        public <T> void put(Class<T> type, T instance) {
            favorites.put(type, instance);
        }

        public <T> T get(Class<T> type) {
            return type.cast(favorites.get(type));
        }
    }
}
