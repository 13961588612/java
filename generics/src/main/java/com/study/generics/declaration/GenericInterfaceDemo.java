package com.study.generics.declaration;

/**
 * 知识点 2.2：泛型接口
 * 实现类可以保留类型参数，也可以固定为具体类型。
 */
public class GenericInterfaceDemo {

    public static void main(String[] args) {
        Converter<String, Integer> len = String::length;
        System.out.println("length of 'hello': " + len.convert("hello"));

        StringConverter upper = s -> s.toUpperCase();
        System.out.println("upper: " + upper.convert("hello"));
    }

    interface Converter<F, T> {
        T convert(F from);
    }

    /** 实现类保留类型参数 */
    static class GenericConverter<F, T> implements Converter<F, T> {
        @Override
        public T convert(F from) {
            return null;
        }
    }

    /** 实现类固定类型参数 — 专业写法 */
    interface StringConverter extends Converter<String, String> {
    }
}
