package com.study.generics.reflection;

import java.util.List;

/**
 * 知识点 9.4：Super Type Token 使用示例
 */
public class SuperTypeTokenDemo {

    public static void main(String[] args) {
        SuperTypeToken<List<String>> token = new SuperTypeToken<List<String>>() {};
        System.out.println("token = " + token);
        System.out.println("type = " + token.getType());
    }
}
