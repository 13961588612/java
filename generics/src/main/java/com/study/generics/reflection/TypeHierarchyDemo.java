package com.study.generics.reflection;

import java.lang.reflect.*;
import java.util.List;
import java.util.Map;

/**
 * 知识点 9.1：Type 体系
 */
public class TypeHierarchyDemo {

    public static void main(String[] args) throws Exception {
        Field listField = Sample.class.getDeclaredField("names");
        Type type = listField.getGenericType();
        System.out.println("List<String> → " + type.getClass().getSimpleName() + ": " + type);

        if (type instanceof ParameterizedType) {
            ParameterizedType pt = (ParameterizedType) type;
            System.out.println("  raw type: " + pt.getRawType());
            System.out.println("  type args: " + java.util.Arrays.toString(pt.getActualTypeArguments()));
        }

        Field mapField = Sample.class.getDeclaredField("scores");
        Type mapType = mapField.getGenericType();
        System.out.println("Map<K,V> → " + mapType);

        Field arrayField = Sample.class.getDeclaredField("matrix");
        Type arrayType = arrayField.getGenericType();
        if (arrayType instanceof GenericArrayType) {
            System.out.println("GenericArrayType: " + arrayType);
        }
    }

    static class Sample {
        List<String> names;
        Map<String, Integer> scores;
        List<String>[] matrix;
    }
}
