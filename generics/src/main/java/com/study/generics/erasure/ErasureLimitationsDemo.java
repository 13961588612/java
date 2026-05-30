package com.study.generics.erasure;

/**
 * 知识点 6.2：擦除导致的限制 — 不能 new T()、instanceof T、不能 T[]
 */
public class ErasureLimitationsDemo {

    public static void main(String[] args) {
        // 不能 new T()
        String s = Factory.create(String.class);
        System.out.println("Factory.create: " + s);

        // 不能用 instanceof T
        if (s instanceof String) {
            System.out.println("instanceof String: true");
        }

        // 不能用 T[]，见 GenericArrayPatternDemo
        Object[] workaround = new Object[10];
        System.out.println("workaround array length: " + workaround.length);
    }

    static class Factory {
        static <T> T create(Class<T> clazz) {
            try {
                return clazz.newInstance();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
