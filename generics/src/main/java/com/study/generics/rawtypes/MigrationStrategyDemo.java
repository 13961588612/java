package com.study.generics.rawtypes;

import java.util.ArrayList;
import java.util.List;

/**
 * 知识点 7.3：迁移策略 — 逐步参数化遗留代码
 */
public class MigrationStrategyDemo {

    public static void main(String[] args) {
        LegacyCache cache = new LegacyCache();
        cache.put("key", "value");

        // 迁移：包装为类型安全 API
        TypedCache<String> typed = new TypedCache<>(cache);
        typed.put("name", "Alice");
        System.out.println("get = " + typed.get("name"));
    }

    /** 模拟遗留 raw type 代码 */
    @SuppressWarnings({"rawtypes", "unchecked"})
    static class LegacyCache {
        private List store = new ArrayList();

        void put(Object key, Object value) {
            store.add(new Object[]{key, value});
        }

        Object get(Object key) {
            for (Object item : store) {
                Object[] pair = (Object[]) item;
                if (pair[0].equals(key)) {
                    return pair[1];
                }
            }
            return null;
        }
    }

    /** 迁移层：对外提供类型安全 */
    static class TypedCache<V> {
        private final LegacyCache delegate;

        TypedCache(LegacyCache delegate) {
            this.delegate = delegate;
        }

        void put(String key, V value) {
            delegate.put(key, value);
        }

        @SuppressWarnings("unchecked")
        V get(String key) {
            return (V) delegate.get(key);
        }
    }
}
