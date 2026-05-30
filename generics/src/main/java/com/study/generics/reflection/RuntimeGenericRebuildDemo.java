package com.study.generics.reflection;

import java.lang.reflect.Type;
import java.util.List;

/**
 * 知识点 9.5：运行时泛型重建 — 框架级代码必备
 */
public class RuntimeGenericRebuildDemo {

    public static void main(String[] args) {
        GenericRepository<User> repo = new GenericRepository<>(User.class);
        System.out.println("entity class: " + repo.getEntityClass());

        Type listType = new TypeReference<List<User>>() {}.getType();
        System.out.println("rebuilt List<User>: " + listType);
    }

    static class User {
        private String name;

        User(String name) {
            this.name = name;
        }
    }

    static class GenericRepository<T> {
        private final Class<T> entityClass;

        GenericRepository(Class<T> entityClass) {
            this.entityClass = entityClass;
        }

        Class<T> getEntityClass() {
            return entityClass;
        }
    }
}
