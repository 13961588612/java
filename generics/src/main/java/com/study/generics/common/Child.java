package com.study.generics.common;

public class Child<T> extends Parent<T> {

    public Child(T value) {
        super(value);
    }

    @Override
    public String describe() {
        return "Child<" + (getValue() == null ? "null" : getValue().getClass().getSimpleName()) + ">";
    }
}
