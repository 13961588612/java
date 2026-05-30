package com.study.generics.patterns;

/**
 * 知识点 10.1：泛型工厂
 */
public class GenericFactoryDemo {

    public static void main(String[] args) {
        String s = GenericFactory.create(String.class);
        Integer i = GenericFactory.create(Integer.class, 42);

        System.out.println("String: '" + s + "'");
        System.out.println("Integer: " + i);
    }

    static class GenericFactory {
        static <T> T create(Class<T> clazz) {
            try {
                return clazz.newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        static <T> T create(Class<T> clazz, T defaultValue) {
            try {
                T instance = clazz.newInstance();
                return instance != null ? instance : defaultValue;
            } catch (Exception e) {
                return defaultValue;
            }
        }
    }
}
