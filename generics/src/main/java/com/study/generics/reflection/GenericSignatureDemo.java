package com.study.generics.reflection;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

/**
 * 知识点 9.2：获取字段/方法的泛型签名
 */
public class GenericSignatureDemo {

    public static void main(String[] args) {
        Type type = new StringListHolder().getGenericSuperclass();
        System.out.println("generic superclass: " + type);

        if (type instanceof ParameterizedType) {
            ParameterizedType pt = (ParameterizedType) type;
            Type[] args = pt.getActualTypeArguments();
            System.out.println("type argument: " + args[0]);
        }
    }

    static class StringListHolder extends Holder<List<String>> {
    }

    static class Holder<T> {
    }
}
