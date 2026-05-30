package com.study.generics.arrays;

import java.util.Arrays;

/**
 * 知识点 8.2：(T[]) new Object[n] 模式 + @SuppressWarnings
 */
public class GenericArrayPatternDemo {

    public static void main(String[] args) {
        GenericStack<String> stack = new GenericStack<>(3);
        stack.push("a");
        stack.push("b");
        System.out.println("pop = " + stack.pop());
        System.out.println("pop = " + stack.pop());
    }

    static class GenericStack<T> {
        private Object[] elements;
        private int size;

        @SuppressWarnings("unchecked")
        GenericStack(int capacity) {
            this.elements = new Object[capacity];
        }

        void push(T element) {
            elements[size++] = element;
        }

        @SuppressWarnings("unchecked")
        T pop() {
            return (T) elements[--size];
        }

        @SuppressWarnings("unchecked")
        T[] toArray(T[] sample) {
            return (T[]) Arrays.copyOf(elements, size, sample.getClass());
        }
    }
}
