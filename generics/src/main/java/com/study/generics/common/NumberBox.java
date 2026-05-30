package com.study.generics.common;

public class NumberBox extends Box<Number> {

    public NumberBox(Number value) {
        super(value);
    }

    public double doubleValue() {
        return getValue().doubleValue();
    }
}
