package com.study.generics.reflection;

import java.lang.reflect.Type;
import java.util.List;

/**
 * 知识点 9.3：类型令牌（Type Token）
 */
public class TypeTokenDemo {

    public static void main(String[] args) {
        Type stringListType = new TypeReference<List<String>>() {}.getType();
        System.out.println("List<String> type: " + stringListType);

        Type mapType = new TypeReference<java.util.Map<String, Integer>>() {}.getType();
        System.out.println("Map<String,Integer> type: " + mapType);
    }
}
