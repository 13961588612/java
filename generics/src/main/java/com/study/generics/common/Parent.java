package com.study.generics.common;

public class Parent<T> {

    private T value;

    public Parent(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public String describe() {
        return "Parent<" + (value == null ? "null" : value.getClass().getSimpleName()) + ">";
    }
}
