package com.study.generics.inheritance;

import com.study.generics.common.Child;
import com.study.generics.common.Parent;

/**
 * 知识点 5.1：泛型类继承 Child<T> extends Parent<T>
 */
public class GenericInheritanceDemo {

    public static void main(String[] args) {
        Child<String> child = new Child<>("inheritance");
        Parent<String> parent = child;

        System.out.println(child.describe());
        System.out.println("parent value = " + parent.getValue());
    }
}
