package com.study.generics.inheritance;

/**
 * 知识点 5.3：泛型接口多实现
 */
public class MultipleInterfaceDemo {

    public static void main(String[] args) {
        DualRepository<String, Long> repo = new DualRepositoryImpl();
        repo.save("key", 1L);
        System.out.println("find = " + repo.find("key"));
        System.out.println("exists = " + repo.exists("key"));
    }

    interface Readable<K, V> {
        V find(K key);
    }

    interface Writable<K, V> {
        void save(K key, V value);
    }

    interface DualRepository<K, V> extends Readable<K, V>, Writable<K, V> {
        boolean exists(K key);
    }

    static class DualRepositoryImpl implements DualRepository<String, Long> {
        private java.util.Map<String, Long> store = new java.util.HashMap<>();

        @Override
        public Long find(String key) {
            return store.get(key);
        }

        @Override
        public void save(String key, Long value) {
            store.put(key, value);
        }

        @Override
        public boolean exists(String key) {
            return store.containsKey(key);
        }
    }
}
