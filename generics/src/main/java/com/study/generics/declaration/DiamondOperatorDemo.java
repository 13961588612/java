package com.study.generics.declaration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 知识点 2.4：钻石操作符 <>（Java 7+，1.8 常用）
 */
public class DiamondOperatorDemo {

    public static void main(String[] args) {
        // 最佳实践：右侧省略重复类型
        List<String> list = new ArrayList<>();
        Map<String, List<Integer>> map = new HashMap<>();

        list.add("diamond");
        map.put("scores", new ArrayList<>());

        System.out.println("list = " + list);
        System.out.println("map = " + map);

        // 匿名内部类不能省略（Java 8 限制）
        List<String> anonymous = new ArrayList<String>() {
            {
                add("anonymous");
            }
        };
        System.out.println("anonymous = " + anonymous);
    }
}
