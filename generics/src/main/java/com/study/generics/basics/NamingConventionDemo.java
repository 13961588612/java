package com.study.generics.basics;

import java.util.Map;

/**
 * 知识点 1.5：泛型命名约定
 * T=Type, E=Element, K=Key, V=Value, N=Number, R=Return
 */
public class NamingConventionDemo {

    public static void main(String[] args) {
        Map<String, Integer> map = java.util.Collections.singletonMap("score", 100);
        System.out.println("Map<K,V>: " + map);

        Repository<UserEntity, Long> repo = new InMemoryRepository();
        repo.save(new UserEntity(1L, "Alice"));
        System.out.println("Repository<T,ID>: " + repo.findById(1L));
    }

    interface Repository<T, ID> {
        T findById(ID id);
        void save(T entity);
    }

    static class UserEntity {
        private final Long id;
        private final String name;

        UserEntity(Long id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return "UserEntity{id=" + id + ", name='" + name + "'}";
        }
    }

    static class InMemoryRepository implements Repository<UserEntity, Long> {
        private UserEntity entity;

        @Override
        public UserEntity findById(Long id) {
            return entity;
        }

        @Override
        public void save(UserEntity entity) {
            this.entity = entity;
        }
    }
}
