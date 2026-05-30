package com.study.generics.patterns;

import com.study.generics.common.Entity;
import com.study.generics.common.User;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 知识点 10.8：泛型 DAO/Repository 分层
 */
public class GenericRepositoryDemo {

    public static void main(String[] args) {
        Repository<User, Long> repo = new InMemoryRepository<>();
        User user = new User(1L, "Alice");
        repo.save(user);

        Optional<User> found = repo.findById(1L);
        System.out.println("found = " + found.orElse(null));
    }

    interface Repository<T extends Entity<ID>, ID extends Serializable> {
        Optional<T> findById(ID id);
        void save(T entity);
    }

    static class InMemoryRepository implements Repository<User, Long> {
        private final Map<Long, User> store = new HashMap<>();

        @Override
        public Optional<User> findById(Long id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void save(User entity) {
            store.put(entity.getId(), entity);
        }
    }
}
