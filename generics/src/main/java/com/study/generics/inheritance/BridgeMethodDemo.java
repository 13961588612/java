package com.study.generics.inheritance;

/**
 * 知识点 5.5：桥接方法（Bridge Methods）
 * 编译器为类型擦除后的签名兼容生成 synthetic 方法。
 * 可用 javap -c BridgeMethodDemo 观察。
 */
public class BridgeMethodDemo {

    public static void main(String[] args) {
        StringNode node = new StringNode("bridge");
        Node<String> ref = node;
        System.out.println("value = " + ref.getValue());
        ref.setValue("updated");
        System.out.println("updated = " + node.getValue());
    }

    abstract static class Node<T> {
        abstract T getValue();
        abstract void setValue(T value);
    }

    static class StringNode extends Node<String> {
        private String value;

        StringNode(String value) {
            this.value = value;
        }

        @Override
        String getValue() {
            return value;
        }

        @Override
        void setValue(String value) {
            this.value = value;
        }
    }
}
