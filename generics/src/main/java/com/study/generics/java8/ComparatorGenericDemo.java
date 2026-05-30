package com.study.generics.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * 知识点 12.3：Comparator.comparing 泛型链
 */
public class ComparatorGenericDemo {

    public static void main(String[] args) {
        List<User> users = Arrays.asList(
                new User("Charlie", 30),
                new User("Alice", 25),
                new User("Bob", 28)
        );

        users.sort(Comparator.comparing(User::getName));
        System.out.println("by name: " + users);

        users.sort(Comparator.comparingInt(User::getAge).reversed());
        System.out.println("by age desc: " + users);
    }

    static class User {
        private final String name;
        private final int age;

        User(String name, int age) {
            this.name = name;
            this.age = age;
        }

        String getName() {
            return name;
        }

        int getAge() {
            return age;
        }

        @Override
        public String toString() {
            return name + "(" + age + ")";
        }
    }
}
