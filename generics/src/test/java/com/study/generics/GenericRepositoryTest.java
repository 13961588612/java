package com.study.generics;

import com.study.generics.common.Entity;
import com.study.generics.common.User;
import org.junit.Test;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class GenericRepositoryTest {

    @Test
    public void saveAndFindUser() {
        Repository<User, Long> repo = new InMemoryRepository<>();
        User user = new User(1L, "Alice");
        repo.save(user);

        Optional<User> found = repo.findById(1L);
        assertTrue(found.isPresent());
        assertEquals("Alice", found.get().getName());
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
