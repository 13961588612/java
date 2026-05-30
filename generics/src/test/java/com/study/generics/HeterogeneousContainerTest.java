package com.study.generics;

import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class HeterogeneousContainerTest {

    @Test
    public void putAndGetWithTypeSafeCast() {
        Favorites favorites = new Favorites();
        favorites.put(String.class, "hello");
        favorites.put(Integer.class, 42);

        assertEquals("hello", favorites.get(String.class));
        assertEquals(Integer.valueOf(42), favorites.get(Integer.class));
    }

    static class Favorites {
        private final Map<Class<?>, Object> favorites = new HashMap<>();

        <T> void put(Class<T> type, T instance) {
            favorites.put(type, instance);
        }

        <T> T get(Class<T> type) {
            return type.cast(favorites.get(type));
        }
    }
}
